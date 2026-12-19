package com.yy.transvod.player.mediacodec;

import android.media.MediaFormat;
import com.yy.transvod.player.common.MixAudioExtraInfo;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes10.dex */
public final class NativeFfmpeg {
    private static final Integer sMixAudioExtraInfoKey = null;
    private static final Integer sSendStampKey = null;
    private static final String tag = "NativeFfmpeg";
    private WeakReference<Callback> mCallback;
    private long mNativeHandle;

    public interface Callback {
        void onFormatChanged(MediaInfo r1);
    }

    static {
        sMixAudioExtraInfoKey = 1;
        sSendStampKey = 2;
    }

    public NativeFfmpeg() {
    }

    public static ArrayList<MixAudioExtraInfo> fetchMixAudioExtraInfo(TreeMap<Integer, Object> r2) {
        if (r2 == null) goto L5;
    L7:
        Object r3 = r2.get(sMixAudioExtraInfoKey);
        if (r3 != null) goto L11;
        return null;
    L11:
        return (ArrayList) r3;
    L5:
        if (r2.isEmpty() == false) goto L7;
        return null;
    }

    public static ArrayList<Long> fetchSendStamp(TreeMap<Integer, Object> r2) {
        if (r2 == null) goto L5;
    L7:
        Object r3 = r2.get(sSendStampKey);
        if (r3 != null) goto L11;
        return null;
    L11:
        return (ArrayList) r3;
    L5:
        if (r2.isEmpty() == false) goto L7;
        return null;
    }

    public static native void nativeClassInit();

    private native int native_create(int r1, MediaFormat r2);

    private native int native_decode(ByteBuffer r1, ByteBuffer r2, boolean r3);

    private native void native_destroy();

    private native int native_receive_frame(ByteBuffer r1, TreeMap<Integer, Object> r2, TreeMap<String, Object> r3);

    private native void native_release();

    private native void native_reset_media_info();

    private native int native_send_packet(ByteBuffer r1, boolean r2, byte[] r3, long r4, long r6);

    private native void native_setup();

    private void onFormatChanged(MediaInfo r2) {
        WeakReference<Callback> r0 = this.mCallback;
        if (r0 == null) goto L5;
        Callback r1 = r0.get();
    L6:
        if (r1 == null) goto L9;
        r1.onFormatChanged(r2);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public int create(int r6, MediaFormat r7) {
        if (this.mNativeHandle == 0) goto L5;
        return 0;
    L5:
        return native_create(r6, r7);
    }

    public int decode(ByteBuffer r6, ByteBuffer r7, boolean r8) {
        if (this.mNativeHandle != 0) goto L5;
        return -1;
    L5:
        return native_decode(r6, r7, r8);
    }

    public void destroy() {
        if (this.mNativeHandle == 0) goto L5;
        native_destroy();
    L5:
        this.mNativeHandle = 0;
    }

    public int receive_frame(ByteBuffer r6, TreeMap<Integer, Object> r7, TreeMap<String, Object> r8) {
        if (this.mNativeHandle != 0) goto L5;
        return -1;
    L5:
        return native_receive_frame(r6, r7, r8);
    }

    public void resetMediaInfo() {
        if (this.mNativeHandle == 0) goto L6;
        native_reset_media_info();
        return;
    }

    public int send_packet(ByteBuffer r6, boolean r7, byte[] r8, long r9, long r11) {
        if (this.mNativeHandle != 0) goto L5;
        return -1;
    L5:
        return native_send_packet(r6, r7, r8, r9, r11);
    }

    public void setCallback(Callback r2) {
        this.mCallback = new WeakReference(r2);
    }
}
