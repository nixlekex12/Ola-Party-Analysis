package com.yy.voice.mediav1impl.room;

import com.thunder.livesdk.IThunderLogCallback;
import com.yy.base.env.l;
import com.yy.base.featurelog.d;
import com.yy.base.g;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements IThunderLogCallback {
    public b() {
    }

    @Override // com.thunder.livesdk.IThunderLogCallback
    public void onThunderLogWithLevel(int r6, @Nullable String r7, @Nullable String r8) {
        if (g.f == true) goto L5;
        if (r6 != 0) goto L15;
        return;
    L15:
        if (r6 == 1) goto L30;
        if (r6 == 3) goto L24;
        if (r6 == 4) goto L23;
        if (r6 == 10) goto L23;
        if (l.I() == false) goto L22;
        if (r6 > 4) goto L22;
        return;
    L22:
        d.b("FTYYSDK", String.valueOf(r8), new Object[0]);
        return;
    L23:
        d.a("FTYYSDK", String.valueOf(r8), new Object[0]);
        return;
    L24:
        d.d("FTYYSDK", String.valueOf(r8), new Object[0]);
        return;
    L30:
        return;
    L5:
        if (r6 == 2) goto L12;
        if (r6 == 3) goto L11;
        if (r6 == 4) goto L10;
        if (r6 == 10) goto L12;
        return;
    L10:
        d.a("FTYYSDK", String.valueOf(r8), new Object[0]);
        return;
    L11:
        d.d("FTYYSDK", String.valueOf(r8), new Object[0]);
        return;
    L12:
        d.b("FTYYSDK", String.valueOf(r8), new Object[0]);
    }
}
