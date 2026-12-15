#include <pthread.h>
#include <jni.h>
#include <string>
#include "ESP.h"
#include "Hacks.h"

ESP espOverlay;
int type=1,utype=2;

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_Overlay_DrawOn(JNIEnv *env, jclass , jobject espView, jobject canvas) {
    espOverlay = ESP(env, espView, canvas);
    if (espOverlay.isValid()){
        DrawESP(espOverlay, espOverlay.getWidth(), espOverlay.getHeight());
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_Overlay_Close(JNIEnv *,  jobject ) {
    Close();
    options.openState=-1;
}

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_SettingValue(JNIEnv *,  jobject ,jint code,jboolean jboolean1) {
    switch((int)code){
        case 2:
            isPlayerLine = jboolean1;  break;
        case 3:
            isPlayerBox = jboolean1;   break;
        case 4:
            isSkeletonBones = jboolean1;  break;
        case 5:
            isPlayerDist = jboolean1;  break;
        case 6:
            isPlayerHealth = jboolean1;  break;
        case 7:
            isPlayerName = jboolean1;  break;
        case 8:
            isPlayerHead = jboolean1;  break;
        case 9:
            isPlayer360Alert = jboolean1;  break;
        case 10:
            isPlayerWeapon=jboolean1;  break;
        case 11:
            isGrenadeWarning=jboolean1; break;
        case 12:
            isVisibility=jboolean1; break;
        case 20:
            isPlayerWeaponText = jboolean1;
            break;
            //Aimbot Function
        case 13:
            if(jboolean1 != 0)
                options.openState=0;
            else
                options.openState=-1;
            break;
        case 14:
            options.pour=jboolean1;
            break;
        case 15:
            options.tracingStatus=jboolean1;
            break;
        case 28:
            options.iBot=jboolean1;
            break;
    }
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_Aimbott(JNIEnv *,  jobject ,jint code,jboolean jboolean1) {
    switch((int)code){
        case 13:
            if(jboolean1 != 0)
                options.openState=0;
            else
                options.openState=-1;
            break;
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_Range(JNIEnv *,  jobject ,jint range) {
    options.aimingRange=1+range;
}

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_distances(JNIEnv *,  jobject ,jint distances) {
    options.aimingDistance=distances;
}

extern "C"
JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_recoil(JNIEnv *env, jobject thiz, jint recoil) {
    options.Recoil = recoil;
}

extern "C"
JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_Bulletspeed(JNIEnv *env, jobject thiz, jint bulletspeed) {
    options.bulletSpeed = bulletspeed;
}

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_Target(JNIEnv *,  jobject ,jint target) {
    options.aimbotmode=target;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_AimWhen(JNIEnv *,  jobject ,jint state) {
    options.aimingState=state;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_AimBy(JNIEnv *,  jobject ,jint aimby) {
    options.priority=aimby;
}

extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setlinethicknes(JNIEnv *,  jobject ,jint tebal) {
    setLineThicknes=tebal;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setboxthicknes(JNIEnv *,  jobject ,jint tebal) {
    setBoxThicknes=tebal;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setskelthicknes(JNIEnv *,  jobject ,jint tebal) {
    setSkelThicknes=tebal;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setPositionLine(JNIEnv *,  jobject ,jint pos) {
    setposline=pos;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setBoxType(JNIEnv *,  jobject ,jint boxtype) {
    boxstyle=boxtype;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setCountType(JNIEnv *,  jobject ,jint couttype) {
    countStyle=couttype;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setHealthType(JNIEnv *,  jobject ,jint healthtype) {
    stylehealth=healthtype;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setAlertType(JNIEnv *,  jobject ,jint alerttype) {
    stylealert=alerttype;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setLineColor(JNIEnv *,  jobject ,jint a, jint r, jint g, jint b) {
    clrLineA=a;
    clrLineR=r;
    clrLineG=g;
    clrLineB=b;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setBoxColor(JNIEnv *,  jobject ,jint a, jint r, jint g, jint b) {
    clrBoxA=a;
    clrBoxR=r;
    clrBoxG=g;
    clrBoxB=b;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setSkelColor(JNIEnv *,  jobject ,jint a, jint r, jint g, jint b) {
    clrSkelA=a;
    clrSkelR=r;
    clrSkelG=g;
    clrSkelB=b;
}
extern "C" JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_setHeadColor(JNIEnv *,  jobject ,jint a, jint r, jint g, jint b) {
    clrHeadA=a;
    clrHeadR=r;
    clrHeadG=g;
    clrHeadB=b;
}
extern "C" JNIEXPORT jboolean JNICALL
Java_com_antiban_activity_drawing_Overlay_getReady(JNIEnv *, jclass ,int typeofgame) {
    int sockCheck=1;

    if (!Create()) {
        perror("Creation failed");
        return false;
    }
    setsockopt(sock,SOL_SOCKET,SO_REUSEADDR,&sockCheck, sizeof(int));
    if (!Bind()) {
        perror("Bind failed");
        return false;
    }

    if (!Listen()) {
        perror("Listen failed");
        return false;
    }
    if (Accept()) {
        SetValue sv{};
        sv.mode=typeofgame;
        sv.type=utype;
        send((void*)&sv,sizeof(sv));
        return true;
    }
}

int Register1(JNIEnv *env) {
    JNINativeMethod methods[] = {{"Check", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", (void *) native_Check}};
    jclass clazz = env->FindClass("com/antiban/activity/LoginActivity");
    if (!clazz)
        return -1;
    if (env->RegisterNatives(clazz, methods, sizeof(methods) / sizeof(methods[0])) != 0)
        return -1;
    return 0;
}

JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM *vm, void *reserved) {
    JNIEnv *env;
    vm->GetEnv((void **) &env, JNI_VERSION_1_6);
    if (Register1(env) != 0)
        return -1;
    return JNI_VERSION_1_6;
}

extern "C"
JNIEXPORT void JNICALL
Java_com_antiban_activity_drawing_MenuFloatingView_SettingMemory(JNIEnv *env, jobject thiz, jint setting_code,
                                                   jboolean value) {
    switch((int)setting_code){
        case 1:
            memory.WideView = value;
            break;
        case 2:
            memory.SmallCrosshair = value;
            break;
        case 3:
            memory.Aimlock = value;
            break;
			case 4:
            memory.ZeroRecoil = value;
            break;
		
    }
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_LoginActivity_GetKey(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("https://t.me/"));
    // Link Owner
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_fragmentActivity_HomeActivity_EXP(JNIEnv *env, jclass clazz) {
    return env->NewStringUTF(EXP.c_str());
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_downloader_DownloadZip_ewrhhj(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("remover.sh")); // Move Files To Folder
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_downloader_DownloadZip_pw(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("TMKC")); // Password Zip
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_MainActivity_urldata(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE(" bypass link daldo")); // Lokation Data bypass
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_drawing_Draw_MainMenu_urldata(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("bypass link daldo"));
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_drawing_downloader_DownloadZip_pw(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("TMKC"));

}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_drawing_downloader_DownloadZip_ewrhhj(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(OBFUSCATE("remover.sh"));

}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_antiban_activity_drawing_Draw_MainMenu_EXP(JNIEnv *env, jclass clazz) {
    return env->NewStringUTF(EXP.c_str());
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_activitystart_SplashActivity_LinkPhp(JNIEnv *env, jclass clazz) {
    return env->NewStringUTF(OBFUSCATE(""));
}
