#include <jni.h>
#include <dlfcn.h>
#include "game-activity/native_app_glue/android_native_app_glue.h"

void (*mMainFunc)(struct android_app *) = nullptr;

extern "C" {
void android_main(struct android_app *state) {
    mMainFunc(state);
}
}

extern "C"
JNIEXPORT void JNICALL
Java_org_thelauncher_app_core_launcher_LibraryLoader_nativeOnLauncherLoaded(JNIEnv *env,
                                                                            jobject thiz,
                                                                            jstring lib_path) {
    const char *mNativeLibPath = env->GetStringUTFChars(lib_path, nullptr);
    void *image = dlopen(mNativeLibPath, RTLD_LAZY);
    mMainFunc = (void (*)(struct android_app *)) dlsym(image, "android_main");
    dlclose(image);
    env->ReleaseStringUTFChars(lib_path, mNativeLibPath);
}