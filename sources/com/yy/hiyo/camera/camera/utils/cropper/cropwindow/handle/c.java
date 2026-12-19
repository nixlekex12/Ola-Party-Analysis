package com.yy.hiyo.camera.camera.utils.cropper.cropwindow.handle;

import android.graphics.Rect;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.Edge;

/* JADX INFO: loaded from: classes6.dex */
abstract class c {
    private Edge a;
    private Edge b;
    private com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.a c;

    c(Edge r2, Edge r3) {
        this.a = r2;
        this.b = r3;
        this.c = new com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.a(r2, r3);
    }

    private float c(float r5, float r6) {
        Edge r0 = this.b;
        Edge r1 = Edge.LEFT;
        if (r0 != r1) goto L5;
        float r2 = r5;
    L6:
        Edge r3 = this.a;
        Edge r4 = Edge.TOP;
        if (r3 != r4) goto L9;
        float r7 = r6;
    L10:
        Edge r8 = this.b;
        Edge r9 = Edge.RIGHT;
        if (r8 == r9) goto L14;
        r5 = r9.getCoordinate();
    L14:
        Edge r10 = this.a;
        Edge r11 = Edge.BOTTOM;
        if (r10 == r11) goto L19;
        r6 = r11.getCoordinate();
    L19:
        return com.yy.hiyo.camera.camera.utils.cropper.util.a.a(r2, r7, r5, r6);
    L9:
        r7 = r4.getCoordinate();
        goto L10
    L5:
        r2 = r1.getCoordinate();
        goto L6
    }

    com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.a a() {
        return this.c;
    }

    com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.a b(float r1, float r2, float r3) {
        if (c(r1, r2) <= r3) goto L5;
        com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.a r4 = this.c;
        r4.a = this.b;
        Edge r5 = this.a;
    L6:
        r4.b = r5;
        return this.c;
    L5:
        r4 = this.c;
        r4.a = this.a;
        r5 = this.b;
        goto L6
    }

    abstract void d(float r1, float r2, float r3, Rect r4, float r5);

    void e(float r9, float r10, Rect r11, float r12) {
        com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.a r0 = a();
        Edge r1 = r0.a;
        Edge r2 = r0.b;
        if (r1 == null) goto L5;
        r1.adjustCoordinate(r9, r10, r11, r12, 1.0f);
    L5:
        if (r2 == null) goto L8;
        r2.adjustCoordinate(r9, r10, r11, r12, 1.0f);
        return;
    }
}
