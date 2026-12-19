package org.webrtc.audioengine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes12.dex */
public class VolumeChangeReceiver extends BroadcastReceiver {
    public Context mContext;
    private int mPreCallVolume;
    private int mPreMusicVolume;
    private VolumeChangeListener mVolumeChangeListener;
    private boolean mVolumeChangeRegistered;

    public VolumeChangeReceiver(Context r1, VolumeChangeListener r2) {
        this.mContext = r1;
        this.mVolumeChangeListener = r2;
    }

    public void init() {
        AudioManager r0 = (AudioManager) this.mContext.getSystemService("audio");
        this.mPreCallVolume = r0.getStreamVolume(0);
        this.mPreMusicVolume = r0.getStreamVolume(3);
        IntentFilter r1 = new IntentFilter();     // Catch: Exception -> L5
        r1.addAction("android.media.VOLUME_CHANGED_ACTION");     // Catch: Exception -> L5
        this.mContext.registerReceiver(this, r1);     // Catch: Exception -> L5
        this.mVolumeChangeRegistered = true;     // Catch: Exception -> L5
        AudioManagerAndroid.doLog("[VolumeChangeReceiver]registerVolumeChangeReceiver");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        AudioManagerAndroid.doLog("[VolumeChangeReceiver]VolumeChangeReceiver init failed: " + e.getMessage());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        AudioManager r4 = (AudioManager) this.mContext.getSystemService("audio");
    L12:
        e = move-exception;
        AudioManagerAndroid.doLog("[VolumeChangeReceiver]VolumeChangeReceiver onReceive failed: " + e.getMessage());
        return;
    L4:
        if (r3.getAction().equals("android.media.VOLUME_CHANGED_ACTION") == false) goto L15;
        int r5 = r4.getStreamVolume(0);     // Catch: Exception -> L12
        int r6 = r4.getStreamVolume(3);     // Catch: Exception -> L12
        if (r5 == this.mPreCallVolume) goto L9;
        this.mPreCallVolume = r5;     // Catch: Exception -> L12
        this.mVolumeChangeListener.onSystemVolumeChange(r5);     // Catch: Exception -> L12
        goto L15
    L9:
        if (r6 == this.mPreMusicVolume) goto L15;
        this.mPreMusicVolume = r6;     // Catch: Exception -> L12
        this.mVolumeChangeListener.onSystemVolumeChange(r6);     // Catch: Exception -> L12
    L15:
    }

    public void uninit() {
        if (this.mVolumeChangeRegistered == false) goto L11;
        this.mContext.unregisterReceiver(this);     // Catch: Exception -> L6
        this.mVolumeChangeRegistered = false;     // Catch: Exception -> L6
        AudioManagerAndroid.doLog("[VolumeChangeReceiver]unregisterVolumeChangeReceiver ");     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        AudioManagerAndroid.doLog("[VolumeChangeReceiver]unregisterVolumeChangeReceiver error:" + e.getMessage());
        return;
    }
}
