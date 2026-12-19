package com.yy.hiyo.camera.camera.utils.cropper.cropwindow.handle;

import android.graphics.Rect;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.Edge;

/* JADX INFO: loaded from: classes6.dex */
public final enum Handle extends Enum<Handle> {
    private static final /* synthetic */ Handle[] $VALUES = null;
    public static final Handle BOTTOM = null;
    public static final Handle BOTTOM_LEFT = null;
    public static final Handle BOTTOM_RIGHT = null;
    public static final Handle CENTER = null;
    public static final Handle LEFT = null;
    public static final Handle RIGHT = null;
    public static final Handle TOP = null;
    public static final Handle TOP_LEFT = null;
    public static final Handle TOP_RIGHT = null;
    private c mHelper;

    static {
        final Edge r2 = Edge.TOP;
        final Edge r3 = Edge.LEFT;
        Handle r0 = new Handle("TOP_LEFT", 0, new b(r2, r3));
        TOP_LEFT = r0;
        final Edge r6 = Edge.RIGHT;
        Handle r1 = new Handle("TOP_RIGHT", 1, new b(r2, r6));
        TOP_RIGHT = r1;
        final Edge r9 = Edge.BOTTOM;
        Handle r4 = new Handle("BOTTOM_LEFT", 2, new b(r9, r3));
        BOTTOM_LEFT = r4;
        Handle r7 = new Handle("BOTTOM_RIGHT", 3, new b(r9, r6));
        BOTTOM_RIGHT = r7;
        Handle r10 = new Handle("LEFT", 4, new e(r3));
        LEFT = r10;
        Handle r5 = new Handle("TOP", 5, new d(r2));
        TOP = r5;
        Handle r8 = new Handle("RIGHT", 6, new e(r6));
        RIGHT = r8;
        Handle r11 = new Handle("BOTTOM", 7, new d(r9));
        BOTTOM = r11;
        Handle r12 = new Handle("CENTER", 8, new a());
        CENTER = r12;
        $VALUES = new Handle[]{r0, r1, r4, r7, r10, r5, r8, r11, r12};
    }

    private Handle(String r1, int r2, c r3) {
        super(r1, r2);
        this.mHelper = r3;
    }

    public static Handle valueOf(String r1) {
        return (Handle) Enum.valueOf(Handle.class, r1);
    }

    public static Handle[] values() {
        return (Handle[]) $VALUES.clone();
    }

    public void updateCropWindow(float r7, float r8, float r9, Rect r10, float r11) {
        this.mHelper.d(r7, r8, r9, r10, r11);
    }

    public void updateCropWindow(float r2, float r3, Rect r4, float r5) {
        this.mHelper.e(r2, r3, r4, r5);
    }
}
