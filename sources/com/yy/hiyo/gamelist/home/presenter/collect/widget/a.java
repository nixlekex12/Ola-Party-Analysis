package com.yy.hiyo.gamelist.home.presenter.collect.widget;

import com.opensource.svgaplayer.e;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.base.constants.b;
import com.yy.weight.extensions.k;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements e {
    final /* synthetic */ GameCollectTutorialsLayout a;

    a(GameCollectTutorialsLayout r1) {
        this.a = r1;
    }

    @Override // com.opensource.svgaplayer.e
    public void b(int r5, double r6) {
        if (r5 == 5) goto L19;
        if (r5 != 41) goto L6;
        YYTextView r0 = GameCollectTutorialsLayout.s3(this.a);
        if (r0 == null) goto L22;
    L18:
        k.E(r0);
    L22:
        boolean r1 = true;
        if (5 > r5) goto L26;
        if (r5 > 11) goto L26;
        boolean r7 = true;
    L28:
        if (r7 == false) goto L34;
        float r8 = (r5 - 5) / 6.0f;
        YYTextView r3 = GameCollectTutorialsLayout.s3(this.a);
        if (r3 == null) goto L34;
        r3.setAlpha(r8);
    L34:
        if (41 > r5) goto L37;
        if (r5 > 47) goto L37;
    L38:
        if (r1 == false) goto L44;
        float r9 = (r5 - 41) / 6.0f;
        YYTextView r10 = GameCollectTutorialsLayout.s3(this.a);
        if (r10 == null) goto L45;
        r10.setAlpha(r9);
        return;
    L45:
        return;
    L44:
        return;
    L37:
        r1 = false;
    L26:
        r7 = false;
        goto L28
    L6:
        if (r5 != 82) goto L8;
        YYTextView r2 = GameCollectTutorialsLayout.t3(this.a);
        if (r2 == null) goto L22;
    L21:
        k.Y(r2);
        goto L22
    L8:
        if (r5 != 94) goto L22;
        r0 = GameCollectTutorialsLayout.t3(this.a);
        if (r0 == null) goto L22;
    L19:
        r2 = GameCollectTutorialsLayout.s3(this.a);
        if (r2 == null) goto L22;
        goto L21
    }

    @Override // com.opensource.svgaplayer.e
    public void d() {
    }

    @Override // com.opensource.svgaplayer.e
    public void onFinished() {
        YYTextView r0 = GameCollectTutorialsLayout.s3(this.a);
        if (r0 == null) goto L5;
        k.E(r0);
    L5:
        YYTextView r1 = GameCollectTutorialsLayout.t3(this.a);
        if (r1 == null) goto L8;
        k.E(r1);
    L8:
        k.E(this.a);
        v.r().e(b.g, GameCollectTutorialsLayout.r3(this.a));
    }

    @Override // com.opensource.svgaplayer.e
    public void onPause() {
    }
}
