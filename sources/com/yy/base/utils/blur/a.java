package com.yy.base.utils.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.b;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static Bitmap a(Bitmap r37, int r38, boolean r39) {
        int r0 = r38;
        if (r39 == false) goto L5;
        Bitmap r2 = r37;
    L6:
        if (r0 >= 1) goto L9;
        return null;
    L9:
        int r11 = r2.getWidth();
        int r12 = r2.getHeight();
        int r13 = r11 * r12;
        int[] r14 = new int[r13];
        r2.getPixels(r14, 0, r11, 0, 0, r11, r12);
        int r3 = r11 - 1;
        int r4 = r12 - 1;
        int r5 = (r0 + r0) + 1;
        int[] r6 = new int[r13];
        int[] r7 = new int[r13];
        int[] r8 = new int[r13];
        int[] r9 = new int[Math.max(r11, r12)];
        int r10 = (r5 + 1) >> 1;
        int r15 = r10 * r10;
        int r16 = r15 * 256;
        int[] r17 = new int[r16];
        int r1 = 0;
    L10:
        if (r1 >= r16) goto L12;
        r17[r1] = r1 / r15;
        r1 = r1 + 1;
        goto L10
    L12:
        int[][] r18 = (int[][]) Array.newInstance(Integer.TYPE, new int[]{r5, 3});
        int r19 = r0 + 1;
        int r110 = 0;
        int r111 = 0;
        int r112 = 0;
    L13:
        Bitmap r113 = r2;
        if (r110 >= r12) goto L31;
        int r28 = r12;
        int r20 = 0;
        int r21 = 0;
        int r22 = 0;
        int r23 = 0;
        int r24 = 0;
        int r25 = 0;
        int r26 = 0;
        int r27 = 0;
        int r114 = -r0;
        int r29 = 0;
    L16:
        int r31 = r4;
        int[] r32 = r9;
        if (r114 > r0) goto L23;
        int r30 = r14[r111 + Math.min(r3, Math.max(r114, 0))];
        int[] r33 = r18[r114 + r0];
        r33[0] = (r30 & 16711680) >> 16;
        r33[1] = (r30 & 65280) >> 8;
        r33[2] = r30 & 255;
        int r34 = r19 - Math.abs(r114);
        int r35 = r33[0];
        r29 = r29 + (r35 * r34);
        int r36 = r33[1];
        r20 = r20 + (r36 * r34);
        int r310 = r33[2];
        r21 = r21 + (r34 * r310);
        if (r114 <= 0) goto L21;
        r25 = r25 + r35;
        r26 = r26 + r36;
        r27 = r27 + r310;
    L22:
        r114 = r114 + 1;
        r4 = r31;
        r9 = r32;
        goto L16
    L21:
        r22 = r22 + r35;
        r23 = r23 + r36;
        r24 = r24 + r310;
        goto L22
    L23:
        int r40 = r0;
        int r41 = r29;
        int r42 = 0;
    L24:
        if (r42 >= r11) goto L30;
        r6[r111] = r17[r41];
        r7[r111] = r17[r20];
        r8[r111] = r17[r21];
        int r43 = r41 - r22;
        int r210 = r20 - r23;
        int r211 = r21 - r24;
        int[] r115 = r18[((r40 - r0) + r5) % r5];
        int r212 = r22 - r115[0];
        int r213 = r23 - r115[1];
        int r214 = r24 - r115[2];
        if (r110 != 0) goto L29;
        r32[r42] = Math.min((r42 + r0) + 1, r3);
    L29:
        int r116 = r14[r112 + r32[r42]];
        int r311 = (r116 & 16711680) >> 16;
        r115[0] = r311;
        int r312 = (r116 & 65280) >> 8;
        r115[1] = r312;
        int r117 = r116 & 255;
        r115[2] = r117;
        int r215 = r25 + r311;
        int r216 = r26 + r312;
        int r217 = r27 + r117;
        r41 = r43 + r215;
        r20 = r210 + r216;
        r21 = r211 + r217;
        r40 = (r40 + 1) % r5;
        int[] r118 = r18[r40 % r5];
        int r313 = r118[0];
        r22 = r212 + r313;
        int r314 = r118[1];
        r23 = r213 + r314;
        int r119 = r118[2];
        r24 = r214 + r119;
        r25 = r215 - r313;
        r26 = r216 - r314;
        r27 = r217 - r119;
        r111 = r111 + 1;
        r42 = r42 + 1;
        r17 = r17;
        goto L24
    L30:
        r112 = r112 + r11;
        r110 = r110 + 1;
        r2 = r113;
        r12 = r28;
        r4 = r31;
        r9 = r32;
        goto L13
    L31:
        int r315 = r4;
        int[] r316 = r9;
        int r218 = r12;
        int[] r317 = r17;
        int r44 = 0;
    L32:
        if (r44 >= r11) goto L51;
        int r45 = -r0;
        int r219 = r5;
        int[] r220 = r14;
        int r46 = 0;
        int r120 = 0;
        int r121 = 0;
        int r122 = 0;
        int r123 = 0;
        int r124 = 0;
        int r221 = 0;
        int r47 = r45;
        int r125 = r45 * r11;
        int r48 = 0;
        int r49 = 0;
    L34:
        int r222 = r11;
        if (r47 > r0) goto L44;
        int r223 = Math.max(0, r125) + r44;
        int[] r224 = r18[r47 + r0];
        r224[0] = r6[r223];
        r224[1] = r7[r223];
        r224[2] = r8[r223];
        int r126 = r19 - Math.abs(r47);
        r48 = r48 + (r6[r223] * r126);
        r49 = r49 + (r7[r223] * r126);
        r46 = r46 + (r8[r223] * r126);
        if (r47 <= 0) goto L39;
        r123 = r123 + r224[0];
        r124 = r124 + r224[1];
        r221 = r221 + r224[2];
    L40:
        int r127 = r315;
        if (r47 >= r127) goto L43;
        r125 = r125 + r222;
    L43:
        r47 = r47 + 1;
        r315 = r127;
        r11 = r222;
        goto L34
    L39:
        r120 = r120 + r224[0];
        r121 = r121 + r224[1];
        r122 = r122 + r224[2];
        goto L40
    L44:
        int r128 = r315;
        int r225 = r0;
        int r226 = r44;
        int r50 = r49;
        int r129 = r218;
        int r51 = r48;
        int r52 = 0;
    L45:
        if (r52 >= r129) goto L50;
        r220[r226] = (((r220[r226] & (-16777216)) | (r317[r51] << 16)) | (r317[r50] << 8)) | r317[r46];
        int r53 = r51 - r120;
        int r54 = r50 - r121;
        int r55 = r46 - r122;
        int[] r227 = r18[((r225 - r0) + r219) % r219];
        int r130 = r120 - r227[0];
        int r131 = r121 - r227[1];
        int r132 = r122 - r227[2];
        if (r44 != 0) goto L49;
        r316[r52] = Math.min(r52 + r19, r128) * r222;
    L49:
        int r56 = r316[r52] + r44;
        int r228 = r6[r56];
        r227[0] = r228;
        int r229 = r7[r56];
        r227[1] = r229;
        int r57 = r8[r56];
        r227[2] = r57;
        int r133 = r123 + r228;
        int r134 = r124 + r229;
        int r230 = r221 + r57;
        r51 = r53 + r133;
        r50 = r54 + r134;
        r46 = r55 + r230;
        r225 = (r225 + 1) % r219;
        int[] r58 = r18[r225];
        int r231 = r58[0];
        r120 = r130 + r231;
        int r232 = r58[1];
        r121 = r131 + r232;
        int r59 = r58[2];
        r122 = r132 + r59;
        r123 = r133 - r231;
        r124 = r134 - r232;
        r221 = r230 - r59;
        r226 = r226 + r222;
        r52 = r52 + 1;
        r0 = r38;
        goto L45
    L50:
        r44 = r44 + 1;
        r0 = r38;
        r315 = r128;
        r218 = r129;
        r5 = r219;
        r14 = r220;
        r11 = r222;
        goto L32
    L51:
        int r233 = r11;
        r113.setPixels(r14, 0, r233, 0, 0, r233, r218);
        return r113;
    L5:
        r2 = r37.copy(r37.getConfig(), true);
        goto L6
    }

    @Nullable
    public static Bitmap b(Context r8, Bitmap r9, int r10, float r11) {
        if (r9 != null) goto L4;
    L12:
        m.w("BlurProcess", "blurByRenderscript source is null or recycled", new Object[0]);
        return null;
    L4:
        if (r9.isRecycled() == true) goto L12;
        if (r11 <= 0.0f) goto L9;
        Matrix r6 = new Matrix();
        r6.setScale(r11, r11);
        Bitmap r12 = b.d(r9, 0, 0, r9.getWidth(), r9.getHeight(), r6, false);
        r9.recycle();
    L10:
        RenderScript r13 = RenderScript.create(r8);
        Allocation r14 = Allocation.createFromBitmap(r13, r12);
        Allocation r0 = Allocation.createTyped(r13, r14.getType());
        ScriptIntrinsicBlur r1 = ScriptIntrinsicBlur.create(r13, Element.U8_4(r13));
        r1.setInput(r14);
        r1.setRadius(r10);
        r1.forEach(r0);
        r0.copyTo(r12);
        r14.destroy();
        r0.destroy();
        r1.destroy();
        r13.destroy();
        return r12;
    L9:
        r12 = b.b(r9);
        goto L10
    }
}
