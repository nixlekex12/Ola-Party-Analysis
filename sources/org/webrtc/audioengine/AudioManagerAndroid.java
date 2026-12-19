package org.webrtc.audioengine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaExtractor;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Looper;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes12.dex */
class AudioManagerAndroid implements AudioRoutingListener, VolumeChangeListener, AppBackgroundMonitorListener {
    private static String mAppCachePath = "";
    private boolean initialized;
    private int mAudioLowLatencyOutputFrameSize;
    private boolean mAudioLowLatencySupported;
    private final AudioManager mAudioManager;
    private AudioRoutingController mAudioRoutingController;
    private final Context mContext;
    private int mNativeOutputSampleRate;
    private AppBackgroundMonitor mNotifyAppBackground;
    private int mOutputBufferSize;
    private VolumeChangeReceiver mVolumeBroadcastReceiver;

    static {
    }

    private AudioManagerAndroid(Context r6) {
        this.mContext = r6;
        AudioManager r0 = (AudioManager) r6.getSystemService("audio");
        this.mAudioManager = r0;
        this.mNativeOutputSampleRate = 44100;
        this.mAudioLowLatencyOutputFrameSize = 256;
        String r2 = r0.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (r2 == null) goto L5;
        this.mNativeOutputSampleRate = Integer.parseInt(r2);
        doLog("[AudioManagerAndroid]sampleRateString is: " + r2 + " mNativeOutputSampleRate: " + this.mNativeOutputSampleRate);
    L5:
        String r1 = r0.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (r1 == null) goto L29;
        this.mAudioLowLatencyOutputFrameSize = Integer.parseInt(r1);
    L29:
        this.mAudioLowLatencySupported = r6.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");     // Catch: RuntimeException -> L10
    L27:
        mAppCachePath = this.mContext.getExternalCacheDir().getPath();     // Catch: Exception -> L13
    L16:
        if (this.mAudioLowLatencySupported == false) goto L18;
    L21:
        int r7 = this.mAudioLowLatencyOutputFrameSize;
    L22:
        this.mOutputBufferSize = r7;
        doLog("[AudioManagerAndroid]LowLatencySupported: " + this.mAudioLowLatencySupported + " LowLatencyOutputFrameSize: " + this.mAudioLowLatencyOutputFrameSize + " " + getMinOutputFrameSize(this.mNativeOutputSampleRate, 2));
        int r8 = this.mOutputBufferSize;
        int r3 = this.mNativeOutputSampleRate;
        if (r8 <= ((((r3 * 40) * 2) * 2) / 1000)) goto L25;
        this.mOutputBufferSize = (((r3 * 10) * 2) * 2) / 1000;
    L25:
        this.mAudioRoutingController = new AudioRoutingController(this.mContext, this);
        this.mVolumeBroadcastReceiver = new VolumeChangeReceiver(this.mContext, this);
        this.mNotifyAppBackground = new AppBackgroundMonitor(this.mContext, this);
        return;
    L18:
        if (this.mAudioLowLatencyOutputFrameSize != 256) goto L21;
        r7 = getMinOutputFrameSize(this.mNativeOutputSampleRate, 2);
    L13:
        e = move-exception;
        doLog("[AudioManagerAndroid]getExternalCacheDir failed. exception: " + e.getMessage());
    L10:
        this.mAudioLowLatencySupported = false;
        goto L27
    }

    static /* synthetic */ void access$000(Context r0, int r1) {
        setModeInner(r0, r1);
    }

    public static void doLog(String r0) {
        nativeLogDebugInfo(r0);
    }

    private static int getAndroidOSVersion() {
        return Build.VERSION.SDK_INT;
    }

    private static byte[] getAssetsFileData(Context r7, String r8) {
        BufferedInputStream r1 = null;
        if (r7 != null) goto L5;
    L46:
        return null;
    L5:
        if (r8.isEmpty() == true) goto L46;
        InputStream r9 = r7.getAssets().open(r8);     // Catch: Throwable -> L27 IOException -> L29
        BufferedInputStream r10 = new BufferedInputStream(r9);     // Catch: Throwable -> L27 IOException -> L29
        int r11 = r9.available();     // Catch: IOException -> L25 Throwable -> L39
        ByteBuffer r3 = ByteBuffer.allocateDirect(r11);     // Catch: IOException -> L23 Throwable -> L39
        r3.rewind();     // Catch: IOException -> L21 Throwable -> L39
        byte[] r4 = new byte[1024000];     // Catch: IOException -> L21 Throwable -> L39
        int r5 = 0;
    L13:
        if (r11 <= r5) goto L58;
        int r6 = r10.read(r4);     // Catch: IOException -> L16 Throwable -> L39
        r3.put(r4, 0, r6);     // Catch: IOException -> L16 Throwable -> L39
        r5 = r5 + r6;
    L16:
        IOException e = e;
    L32:
        e.printStackTrace();     // Catch: Throwable -> L39
        if (r10 != null) goto L58;
    L35:
        if (r11 == r5) goto L37;
        return null;
    L37:
        byte[] r12 = new byte[r11];
        r3.rewind();
        r3.get(r12);
        return r12;
    L58:
        r10.close();     // Catch: IOException -> L20
    L20:
        doLog("GetAssetsFile: bufferedInputStream close failed");
    L21:
        e = move-exception;
        e = e;
    L31:
        r5 = 0;
    L23:
        e = move-exception;
        e = e;
        r5 = 0;
        r3 = null;
    L25:
        e = move-exception;
        r5 = 0;
        e = e;
        r3 = null;
        r11 = 0;
    L39:
        th = th;
        r1 = r10;
    L41:
        if (r1 != null) goto L53;
    L45:
        throw th;
    L53:
        r1.close();     // Catch: IOException -> L44
    L44:
        doLog("GetAssetsFile: bufferedInputStream close failed");
        goto L45
    L29:
        e = move-exception;
        e = e;
        r10 = null;
        r3 = null;
        r11 = 0;
    L27:
        th = th;
        goto L41
    }

    private int getAudioLowLatencyOutputFrameSize() {
        return this.mAudioLowLatencyOutputFrameSize;
    }

    private static int getCurDeviceVolume(Context r1, int r2) {
        return ((AudioManager) r1.getSystemService("audio")).getStreamVolume(r2);
    L4:
        doLog("AudioManagerAndroid getMode error");
        return 0;
    }

    @SuppressLint({"PrivateApi"})
    private static String getEMUI() {
        Class<?> r1 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L5
        return (String) r1.getDeclaredMethod("get", new Class[]{String.class}).invoke(r1, new Object[]{"ro.build.version.emui"});
    L5:
        e = move-exception;
        doLog("[AudioManagerAndroid]getEMUI exception: " + e.getMessage());
        return null;
    }

    private static byte[] getExternalCacheDir() {
        return mAppCachePath.getBytes();
    }

    private static int getMaxDeviceVolume(Context r1, int r2) {
        return ((AudioManager) r1.getSystemService("audio")).getStreamMaxVolume(r2);
    L4:
        doLog("AudioManagerAndroid getMode error");
        return 0;
    }

    private static int getMinOutputFrameSize(int r2, int r3) {
        int r0 = r3 * 2;
        if (r3 != 1) goto L5;
        int r4 = 4;
    L7:
        return AudioTrack.getMinBufferSize(r2, r4, 2) / r0;
    L5:
        r4 = 12;
        goto L7
    }

    private static int getMode(Context r1) {
        return ((AudioManager) r1.getSystemService("audio")).getMode();
    L4:
        doLog("AudioManagerAndroid getMode error");
        return 0;
    }

    private int getNativeOutputBufferSize() {
        return this.mOutputBufferSize;
    }

    private int getNativeOutputSampleRate() {
        return this.mNativeOutputSampleRate;
    }

    private static byte[] getSystemProperty(byte[] r2) {
    L12:
        e = move-exception;
        doLog("[AudioManagerAndroid]getSystemProperty error, ex: " + e.getMessage());
        return "".getBytes();
    L3:
        if (new String(r2).equals("ro.product.cpu.abilist") == true) goto L5;
        String r0 = System.getProperty(new String(r2));     // Catch: Exception -> L12
        if (r0 != null) goto L11;
        doLog("[AudioManagerAndroid]getSystemProperty " + r2 + " failed.");     // Catch: Exception -> L12
        return " ".getBytes();
    L11:
        return r0.getBytes();
    L5:
        return Build.SUPPORTED_ABIS[0].getBytes();
    }

    private void init(Context r2) {
        if (this.initialized == false) goto L5;
        return;
    L5:
        doLog("[AudioManagerAndroid]audio mode is: " + this.mAudioManager.getMode());
        this.initialized = true;
    }

    private boolean isAudioLowLatencySupported() {
        return this.mAudioLowLatencySupported;
    }

    public static boolean isHarmonyOS() {
        Class<?> r1 = Class.forName("com.huawei.system.BuildEx");     // Catch: Exception -> L5
        return "harmony".equals(r1.getMethod("getOsBrand", new Class[0]).invoke(r1, new Object[0]));
    L5:
        doLog("isHarmonyOS: get info failed");
        return false;
    }

    private static int isHeadsetPlugin(Context r1) {
        return ((AudioManager) r1.getSystemService("audio")).isWiredHeadsetOn() ? 1 : 0;
    }

    private static boolean isMultiAudioTrackFile(String r6) {
        boolean r0 = false;
        MediaExtractor r1 = new MediaExtractor();     // Catch: Exception -> L14
        r1.setDataSource(r6);     // Catch: Exception -> L14
        int r7 = r1.getTrackCount();     // Catch: Exception -> L14
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= r7) goto L10;
        if (r1.getTrackFormat(r2).getString("mime").contains("audio/") == false) goto L8;
        r3 = r3 + 1;     // Catch: Exception -> L14
    L8:
        r2 = r2 + 1;     // Catch: Exception -> L14
        goto L4
    L10:
        if (r3 <= 1) goto L12;
        r0 = true;
    L12:
        r1.release();     // Catch: Exception -> L14
    L16:
        return r0;
    L14:
        e = move-exception;
        doLog("[AudioManagerAndroid]isMultiAudioTrackFile exception: " + e.getMessage());
        goto L16
    }

    private static int isSpeakerphoneOn(Context r2) {
        return ((AudioManager) r2.getSystemService("audio")).isSpeakerphoneOn() ? 1 : 0;
    L4:
        e = move-exception;
        doLog("[AudioManagerAndroid]isSpeakerphoneOn error, exception: " + e.getMessage());
        return 0;
    }

    private static boolean isSupportHuaWeiSystemKaraoke() {
        boolean r0 = false;
        String r1 = getEMUI();     // Catch: Exception -> L9
        if (r1 == null) goto L11;
        doLog("[AudioManagerAndroid]emuiStr: " + r1);     // Catch: Exception -> L9
        if (Integer.parseInt(r1.substring(10, r1.indexOf("."))) < 10) goto L11;
        r0 = true;
    L11:
        doLog("[AudioManagerAndroid]isSupportHuaWeiSystemKaraoke: " + r0);
        return r0;
    L9:
        e = move-exception;
        doLog("[AudioManagerAndroid]isSupportHuaWeiSystemKaraoke exception: " + e.getMessage());
        goto L11
    }

    private static boolean isSupportVivoSystemKaraoke(Context r5) {
        boolean r1 = false;
        StringTokenizer r2 = new StringTokenizer(((AudioManager) r5.getSystemService("audio")).getParameters("vivo_ktv_mic_type"), ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L12
        if (r2.countTokens() == 2) goto L7;
    L14:
        doLog("[AudioManagerAndroid]isSupportVivoSystemKaraoke: " + r1);
        return r1;
    L7:
        if (r2.nextToken().equals("vivo_ktv_mic_type") == false) goto L14;
        int r6 = Integer.parseInt(r2.nextToken());     // Catch: Exception -> L12
        if (r6 == 1) goto L11;
        if (r6 != 0) goto L14;
    L11:
        r1 = true;
    L12:
        e = move-exception;
        doLog("[AudioManagerAndroid]isSupportVivoSystemKaraoke exception: " + e.getMessage());
        goto L14
    }

    private static native void nativeLogDebugInfo(String r0);

    private native void nativeNotifyAppBackground(boolean r1);

    private native void nativeNotifyAudioRouteChanged(int r1);

    private native void nativeNotifyBluetoothPlug(int r1);

    private native void nativeNotifyBluetoothScoInterrupt(int r1);

    private native void nativeNotifyHeadsetPlug(int r1);

    private native void nativeNotifyPhoneCallReceive(int r1);

    private native void nativeNotifySystemVolumeChange(int r1);

    private int queryAudioOutputRouting() {
        AudioRoutingController r0 = this.mAudioRoutingController;
        if (r0 == null) goto L5;
        int r1 = r0.queryAudioOutputRouting();
    L6:
        doLog("[AudioManagerAndroid]queryAudioOutputRouting: " + r1);
        return r1;
    L5:
        r1 = -1;
        goto L6
    }

    private static void setMode(final Context r2, final int r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        AsyncTask.execute(new AnonymousClass1(r2, r3));
        return;
    L5:
        setModeInner(r2, r3);
    }

    private static void setModeInner(Context r1, int r2) {
        ((AudioManager) r1.getSystemService("audio")).setMode(r2);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        doLog("[AudioManagerAndroid]setMode failed: " + e.getMessage());
    }

    private void setNotify(int r2) {
        if (r2 != 1) goto L5;
        this.mAudioRoutingController.init();
        this.mVolumeBroadcastReceiver.init();
        this.mNotifyAppBackground.init();
        return;
    L5:
        this.mAudioRoutingController.uninit();
        this.mVolumeBroadcastReceiver.uninit();
        this.mNotifyAppBackground.uninit();
    }

    private void setSpeakerphoneOn(Context r1, boolean r2) {
        AudioRoutingController r3 = this.mAudioRoutingController;
        if (r3 == null) goto L6;
        r3.setSpeakerphoneOn(r2);
        return;
    }

    public static boolean setThreadPriorityAudio(int r0) {
        return false;
    }

    private void startOrStopBluetoothSco(Context r1, boolean r2) {
        AudioRoutingController r3 = this.mAudioRoutingController;
        if (r3 == null) goto L6;
        r3.startOrStopBluetoothSco(r2);
        return;
    }

    @Override // org.webrtc.audioengine.AppBackgroundMonitorListener
    public void notifyAppBackground(boolean r1) {
        nativeNotifyAppBackground(r1);
    }

    @Override // org.webrtc.audioengine.AudioRoutingListener
    public void onAudioRoutingChanged(int r1) {
        nativeNotifyAudioRouteChanged(r1);
    }

    @Override // org.webrtc.audioengine.AudioRoutingListener
    public void onBluetoothScoState(int r1) {
        nativeNotifyBluetoothScoInterrupt(r1);
    }

    @Override // org.webrtc.audioengine.AudioRoutingListener
    public void onBluetoothState(int r1) {
        nativeNotifyBluetoothPlug(r1);
    }

    @Override // org.webrtc.audioengine.AudioRoutingListener
    public void onHeadsetState(int r1) {
        nativeNotifyHeadsetPlug(r1);
    }

    @Override // org.webrtc.audioengine.AudioRoutingListener
    public void onPhoneCallState(int r1) {
        nativeNotifyPhoneCallReceive(r1);
    }

    @Override // org.webrtc.audioengine.VolumeChangeListener
    public void onSystemVolumeChange(int r1) {
        nativeNotifySystemVolumeChange(r1);
    }
}
