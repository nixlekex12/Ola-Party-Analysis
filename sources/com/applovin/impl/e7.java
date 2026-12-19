package com.applovin.impl;

import android.media.MediaDrmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e7 implements x7 {
    public e7() {
    }

    @Override // com.applovin.impl.x7
    public x7.a a(byte[] r1, List r2, int r3, HashMap r4) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public void a() {
    }

    @Override // com.applovin.impl.x7
    public void a(x7.b r1) {
    }

    @Override // com.applovin.impl.x7
    public void a(byte[] r1) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public void a(byte[] r1, byte[] r2) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public boolean a(byte[] r1, String r2) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public x7.d b() {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public Map b(byte[] r1) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public byte[] b(byte[] r1, byte[] r2) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public int c() {
        return 1;
    }

    @Override // com.applovin.impl.x7
    public void c(byte[] r1) {
    }

    @Override // com.applovin.impl.x7
    public x4 d(byte[] r1) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.x7
    public byte[] d() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }
}
