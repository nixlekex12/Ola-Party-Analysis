package org.webrtc.audioengine;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import androidx.core.widget.i0;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.audioengine.MainHandler;

/* JADX INFO: loaded from: classes12.dex */
public class AudioRoutingController {
    private BroadcastReceiver bluetoothReceiver;
    private boolean bluetoothReceiverRegistered;
    private final AudioManager mAudioManager;
    private AudioRoutingListener mAudioRoutingListener;
    private boolean mBluetoothConnected;
    private Context mContext;
    private int mCurrentRouter;
    private EventHandler mEventHandler;
    private boolean mHeadsetConnected;
    private BroadcastReceiver mHeadsetPlugReceiver;
    private boolean mIsHeadsetNoMic;
    private boolean mIsHeadsetPlugReceiverRegistered;
    private boolean mIsSpeakPhoneOn;
    private PhoneStateListener mPhoneStateListener;
    private boolean mPhoneStateListenerRegistered;
    private int mTryConnectBtScoTimes;

    private class EventHandler extends Handler {
        final /* synthetic */ AudioRoutingController this$0;

        public EventHandler(AudioRoutingController r1, Looper r2) {
            this.this$0 = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            AudioManagerAndroid.doLog("[AudioRoutingController]EventHandler handleMessage: msg.what: " + r6.what + " ,msg.arg1: " + r6.arg1 + ", mHeadsetConnected: " + AudioRoutingController.access$300(this.this$0) + ", mBluetoothConnected:" + AudioRoutingController.access$400(this.this$0));
            int r0 = r6.what;
            int r1 = 1;
            if (r0 == 1) goto L29;
            int r4 = 2;
            if (r0 == 2) goto L15;
            if (r0 != 3) goto L44;
            int r7 = r6.arg1;
            if (AudioRoutingController.access$300(this.this$0) == false) goto L13;
            return;
        L13:
            if (AudioRoutingController.access$400(this.this$0) == true) goto L38;
        L31:
            AudioRoutingController.access$1200(this.this$0, r7);
            return;
        L38:
            return;
        L44:
            return;
        L15:
            r7 = r6.arg1;
            if (r7 != (-1)) goto L31;
            if (AudioRoutingController.access$300(this.this$0) == true) goto L24;
            AudioRoutingController r8 = this.this$0;
            if (AudioRoutingController.access$1300(r8) == false) goto L23;
            r1 = 3;
        L23:
            AudioRoutingController.access$1200(r8, r1);
            return;
        L24:
            AudioRoutingController r9 = this.this$0;
            if (AudioRoutingController.access$200(r9) == true) goto L28;
            r4 = 0;
        L28:
            AudioRoutingController.access$1200(r9, r4);
            return;
        L29:
            r7 = r6.arg1;
            if (r7 != (-1)) goto L31;
            if (r7 == (-1)) goto L34;
            return;
        L34:
            if (AudioRoutingController.access$400(this.this$0) == false) goto L43;
            AudioRoutingController.access$1200(this.this$0, 5);
            return;
        }
    }

    private class MediaPhoneStateListener extends PhoneStateListener {
        private boolean mInCall;
        final /* synthetic */ AudioRoutingController this$0;

        private MediaPhoneStateListener(AudioRoutingController r1) {
            this.this$0 = r1;
        }

        /* synthetic */ MediaPhoneStateListener(AudioRoutingController r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ boolean access$1000(MediaPhoneStateListener r0) {
            return r0.mInCall;
        }

        static /* synthetic */ boolean access$1002(MediaPhoneStateListener r0, boolean r1) {
            r0.mInCall = r1;
            return r1;
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(final int r4, String r5) {
            if (AudioRoutingController.access$900(this.this$0) == true) goto L5;
            return;
        L5:
            if (AudioRoutingController.access$000(this.this$0) == null) goto L9;
            MainHandler.getInstance().postDelayed(new AnonymousClass1(this, r4), 2000);
            return;
        }
    }

    public AudioRoutingController(Context r2, AudioRoutingListener r3) {
        this.mCurrentRouter = -1;
        this.mHeadsetPlugReceiver = new AnonymousClass1(this);
        this.bluetoothReceiverRegistered = false;
        this.bluetoothReceiver = new AnonymousClass2(this);
        this.mContext = r2;
        this.mAudioRoutingListener = r3;
        this.mAudioManager = (AudioManager) r2.getSystemService("audio");
        this.mEventHandler = new EventHandler(this, Looper.getMainLooper());
    }

    static /* synthetic */ AudioRoutingListener access$000(AudioRoutingController r0) {
        return r0.mAudioRoutingListener;
    }

    static /* synthetic */ void access$100(AudioRoutingController r0, int r1, int r2) {
        r0.sendEvent(r1, r2);
    }

    static /* synthetic */ void access$1200(AudioRoutingController r0, int r1) {
        r0.onAudioRoutingChanged(r1);
    }

    static /* synthetic */ boolean access$1300(AudioRoutingController r0) {
        return r0.mIsSpeakPhoneOn;
    }

    static /* synthetic */ boolean access$200(AudioRoutingController r0) {
        return r0.mIsHeadsetNoMic;
    }

    static /* synthetic */ boolean access$202(AudioRoutingController r0, boolean r1) {
        r0.mIsHeadsetNoMic = r1;
        return r1;
    }

    static /* synthetic */ boolean access$300(AudioRoutingController r0) {
        return r0.mHeadsetConnected;
    }

    static /* synthetic */ boolean access$302(AudioRoutingController r0, boolean r1) {
        r0.mHeadsetConnected = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(AudioRoutingController r0) {
        return r0.mBluetoothConnected;
    }

    static /* synthetic */ boolean access$402(AudioRoutingController r0, boolean r1) {
        r0.mBluetoothConnected = r1;
        return r1;
    }

    static /* synthetic */ String access$500(AudioRoutingController r0, int r1) {
        return r0.scoStateString(r1);
    }

    static /* synthetic */ int access$600(AudioRoutingController r0) {
        return r0.mTryConnectBtScoTimes;
    }

    static /* synthetic */ int access$602(AudioRoutingController r0, int r1) {
        r0.mTryConnectBtScoTimes = r1;
        return r1;
    }

    static /* synthetic */ int access$608(AudioRoutingController r2) {
        int r0 = r2.mTryConnectBtScoTimes;
        r2.mTryConnectBtScoTimes = r0 + 1;
        return r0;
    }

    static /* synthetic */ void access$700(AudioRoutingController r0) {
        r0.listenTelState();
    }

    static /* synthetic */ void access$800(AudioRoutingController r0) {
        r0.notListenTelState();
    }

    static /* synthetic */ boolean access$900(AudioRoutingController r0) {
        return r0.mPhoneStateListenerRegistered;
    }

    private String getAudioRouteDesc(int r1) {
        switch(r1) {
            case -1: goto L17;
            case 0: goto L15;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L5;
            default: goto L3;
        };
    L3:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L5:
        return "HeadsetBluetooth";
    L7:
        return "Loudspeaker";
    L9:
        return "Speakerphone";
    L11:
        return "HeadsetOnly";
    L13:
        return "Earpiece";
    L15:
        return "Headset";
    L17:
        return "Default";
    }

    private boolean hasPermission(Context r3, String r4) {
        if (r3.checkPermission(r4, Process.myPid(), Process.myUid()) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @TargetApi(14)
    private boolean isBluetoothHeadsetConnected() {
        BluetoothAdapter r1 = BluetoothAdapter.getDefaultAdapter();     // Catch: Exception -> L13
        if (r1 != null) goto L7;
        return false;
    L7:
        if (this.mAudioManager.isBluetoothScoAvailableOffCall() == true) goto L9;
        return false;
    L9:
        if (2 != r1.getProfileConnectionState(1)) goto L15;
        return true;
    L15:
        return false;
    L13:
        e = move-exception;
        AudioManagerAndroid.doLog("[AudioRoutingController]detect bluetooth error: " + e.getMessage());
        goto L15
    }

    private boolean isBluetoothScoOn(Context r1) {
        return this.mAudioManager.isBluetoothScoOn();
    }

    private boolean isCurrentlyOnMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    private void listenTelState() {
    L6:
        e = move-exception;
        AudioManagerAndroid.doLog("[AudioRoutingController]MediaPhoneStateListener listenTelState Error, can't listen, " + e.getMessage());
        return;
    L3:
        if (this.mPhoneStateListener != null) goto L11;
        this.mPhoneStateListenerRegistered = true;     // Catch: Exception -> L6
        this.mPhoneStateListener = new MediaPhoneStateListener(this, null);     // Catch: Exception -> L6
        ((TelephonyManager) this.mContext.getSystemService("phone")).listen(this.mPhoneStateListener, 32);     // Catch: Exception -> L6
        return;
    }

    private void notListenTelState() {
    L6:
        e = move-exception;
        AudioManagerAndroid.doLog("[AudioRoutingController]MediaPhoneStateListener notListenTelState Error, can't listen, " + e.getMessage());
        return;
    L3:
        if (this.mPhoneStateListener == null) goto L11;
        ((TelephonyManager) this.mContext.getSystemService("phone")).listen(null, 32);     // Catch: Exception -> L6
        this.mPhoneStateListener = null;     // Catch: Exception -> L6
        this.mPhoneStateListenerRegistered = false;     // Catch: Exception -> L6
        return;
    }

    private void onAudioRoutingChanged(int r3) {
        if (this.mAudioRoutingListener != null) goto L6;
        return;
    L6:
        if (r3 == this.mCurrentRouter) goto L9;
        AudioManagerAndroid.doLog("[AudioRoutingController]onAudioRoutingChanged: " + getAudioRouteDesc(r3));
        this.mAudioRoutingListener.onAudioRoutingChanged(r3);
        this.mCurrentRouter = r3;
        return;
    }

    private void registerBluetoothReceiver() {
        if (Build.VERSION.SDK_INT < 31) goto L38;
        String r4 = "Granted";
        if (i0.a(this.mContext, "android.permission.BLUETOOTH_SCAN") != 0) goto L7;
        String r0 = "Granted";
    L9:
        if (i0.a(this.mContext, "android.permission.BLUETOOTH_ADVERTISE") != 0) goto L11;
        String r6 = "Granted";
    L13:
        if (i0.a(this.mContext, "android.permission.BLUETOOTH_CONNECT") != 0) goto L15;
        String r8 = "Granted";
    L17:
        if (i0.a(this.mContext, "android.permission.BLUETOOTH") != 0) goto L19;
        String r10 = "Granted";
    L21:
        if (i0.a(this.mContext, "android.permission.BLUETOOTH_ADMIN") == 0) goto L24;
        r4 = "Denied";
    L24:
        AudioManagerAndroid.doLog("[AudioRoutingController] Permissions: BLUETOOTH_SCAN - " + r0 + ", BLUETOOTH_ADVERTISE - " + r6 + ", BLUETOOTH_CONNECT - " + r8 + ", BLUETOOTH - " + r10 + ", BLUETOOTH_ADMIN - " + r4);
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_SCAN") == false) goto L31;
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_ADVERTISE") == false) goto L31;
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_CONNECT") == false) goto L31;
    L58:
    L47:
        e = move-exception;
        AudioManagerAndroid.doLog("[AudioRoutingController]registerBluetoothReceiver error, " + e.getMessage());
    L50:
        if (this.mAudioRoutingListener != null) goto L53;
        return;
    L53:
        if (isBluetoothHeadsetConnected() == false) goto L55;
        this.mAudioRoutingListener.onBluetoothState(1);
        this.mBluetoothConnected = true;
    L56:
        String r1 = "[AudioRoutingController]registerBluetoothReceiver";
    L35:
        AudioManagerAndroid.doLog(r1);
        return;
    L55:
        this.mAudioRoutingListener.onBluetoothState(0);
        this.mBluetoothConnected = false;
        goto L56
    L44:
        if (this.bluetoothReceiverRegistered == true) goto L50;
        IntentFilter r2 = new IntentFilter();     // Catch: Exception -> L47
        r2.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");     // Catch: Exception -> L47
        r2.addAction("android.bluetooth.adapter.action.STATE_CHANGED");     // Catch: Exception -> L47
        r2.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");     // Catch: Exception -> L47
        this.mContext.registerReceiver(this.bluetoothReceiver, r2);     // Catch: Exception -> L47
        this.bluetoothReceiverRegistered = true;     // Catch: Exception -> L47
    L31:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH") == true) goto L33;
    L34:
        r1 = "[AudioRoutingController]bluetooth permission for Android 12 failed.";
        goto L35
    L33:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_ADMIN") == true) goto L58;
    L19:
        r10 = "Denied";
        goto L21
    L15:
        r8 = "Denied";
        goto L17
    L11:
        r6 = "Denied";
        goto L13
    L7:
        r0 = "Denied";
        goto L9
    L38:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH") == true) goto L40;
    L57:
        r1 = "[AudioRoutingController]bluetooth permission failed.";
        goto L35
    L40:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_ADMIN") == true) goto L58;
        goto L57
    }

    private void registerHeadsetPlugReceiver() {
        AudioManagerAndroid.doLog("[AudioRoutingController]registerHeadsetPlugReceiver");
        if (this.mIsHeadsetPlugReceiverRegistered == true) goto L6;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.HEADSET_PLUG");
        this.mContext.registerReceiver(this.mHeadsetPlugReceiver, r0);
        this.mIsHeadsetPlugReceiverRegistered = true;
        return;
    }

    private void registerPhoneStateListener() {
        if (isCurrentlyOnMainThread() == false) goto L5;
        AudioManagerAndroid.doLog("[AudioRoutingController]registerPhoneStateListener...run on main thread");
        listenTelState();
        return;
    L5:
        AudioManagerAndroid.doLog("[AudioRoutingController]registerPhoneStateListener...run on async thread");
        MainHandler.getInstance().post(new AnonymousClass3(this));
    }

    private String scoStateString(int r2) {
        if (r2 != 0) goto L6;
        return "SCO_AUDIO_STATE_DISCONNECTED";
    L6:
        if (r2 != 1) goto L10;
        return "SCO_AUDIO_STATE_CONNECTED";
    L10:
        if (r2 != 2) goto L14;
        return "SCO_AUDIO_STATE_CONNECTING";
    L14:
        if (r2 != (-1)) goto L17;
        return "SCO_AUDIO_STATE_ERROR";
    L17:
        return "SCO_NULL";
    }

    private void sendEvent(int r3, int r4) {
        EventHandler r0 = this.mEventHandler;
        if (r0 == null) goto L6;
        Message r5 = r0.obtainMessage(r3, r4, 0);
        this.mEventHandler.sendMessage(r5);
        return;
    }

    private void unRegisterHeadsetPlugReceiver() {
        AudioManagerAndroid.doLog("[AudioRoutingController]unRegisterHeadsetPlugReceiver");
        if (this.mIsHeadsetPlugReceiverRegistered == false) goto L6;
        this.mContext.unregisterReceiver(this.mHeadsetPlugReceiver);
        this.mIsHeadsetPlugReceiverRegistered = false;
        return;
    }

    private void unRegisterPhoneStateListener() {
        if (isCurrentlyOnMainThread() == false) goto L5;
        AudioManagerAndroid.doLog("[AudioRoutingController]unRegisterPhoneStateListener...run on main thread");
        notListenTelState();
        return;
    L5:
        AudioManagerAndroid.doLog("[AudioRoutingController]unRegisterPhoneStateListener...run on async thread");
        MainHandler.getInstance().post(new AnonymousClass4(this));
    }

    private void unregisterBluetoothReceiver() {
        if (Build.VERSION.SDK_INT < 31) goto L12;
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_SCAN") == true) goto L7;
        return;
    L7:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_ADVERTISE") == true) goto L9;
        return;
    L9:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_CONNECT") == true) goto L17;
        return;
    L17:
        if (isBluetoothScoOn(this.mContext) == false) goto L20;
        startOrStopBluetoothSco(false);
    L20:
        if (this.bluetoothReceiverRegistered == false) goto L26;
        this.mContext.unregisterReceiver(this.bluetoothReceiver);
        this.bluetoothReceiverRegistered = false;
        return;
    L26:
        return;
    L12:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH") == true) goto L14;
        return;
    L14:
        if (hasPermission(this.mContext, "android.permission.BLUETOOTH_ADMIN") == true) goto L17;
    }

    public void init() {
        registerBluetoothReceiver();
        registerHeadsetPlugReceiver();
        registerPhoneStateListener();
    }

    public int queryAudioOutputRouting() {
    L18:
        e = move-exception;
        AudioManagerAndroid.doLog("[AudioRoutingController]querySpeakerStatus exception: " + e.getMessage());
        return -1;
    L3:
        if (this.mBluetoothConnected == false) goto L7;
        return 5;
    L7:
        if (this.mAudioManager.isWiredHeadsetOn() == false) goto L14;
        if (this.mIsHeadsetNoMic == true) goto L22;
        return 0;
    L22:
        return 2;
    L14:
        if (this.mAudioManager.isSpeakerphoneOn() == false) goto L16;
        return 3;
    L16:
        return 1;
    }

    public void setSpeakerphoneOn(boolean r3) {
        this.mAudioManager.setSpeakerphoneOn(r3);
        AudioManagerAndroid.doLog("[AudioRoutingController]setSpeakerphoneOn: " + r3);
        this.mIsSpeakPhoneOn = r3;
        if (r3 == false) goto L5;
        int r4 = 3;
    L6:
        sendEvent(3, r4);
        return;
    L5:
        r4 = 1;
        goto L6
    }

    public void startOrStopBluetoothSco(boolean r3) {
        if (r3 == false) goto L4;
        this.mAudioManager.setBluetoothScoOn(true);     // Catch: Exception -> L7
        this.mAudioManager.startBluetoothSco();     // Catch: Exception -> L7
    L5:
        AudioManagerAndroid.doLog("[AudioRoutingController]startOrStopBluetoothSco: " + r3);     // Catch: Exception -> L7
        return;
    L4:
        this.mAudioManager.stopBluetoothSco();     // Catch: Exception -> L7
        this.mAudioManager.setBluetoothScoOn(false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        AudioManagerAndroid.doLog("[AudioRoutingController]startOrStopBluetoothSco exception: " + e.getMessage());
    }

    public void uninit() {
        unregisterBluetoothReceiver();
        unRegisterHeadsetPlugReceiver();
        unRegisterPhoneStateListener();
    }
}
