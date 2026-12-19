package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetGaussianBlurVideoOverlayModule;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.module.operator.imageprocessing.MonetHorizonGaussianBlurOperator;
import com.tencent.monet.module.operator.imageprocessing.MonetVerticalGaussianBlurOperator;
import com.tencent.monet.module.operator.renderprocessing.MonetImageCropOperator;
import com.tencent.monet.module.operator.renderprocessing.MonetOverlayOperator;
import com.tencent.monet.module.operator.renderprocessing.MonetResizeOperator;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetSuperResolutionModule")
public class MonetGaussianBlurVideoOverlayModule extends MonetModuleInner implements IMonetGaussianBlurVideoOverlayModule {
    private static final MonetOperatorData INPUT_DATA = null;
    private b mBlurRect;
    private MonetOperator mCropOperator;
    private MonetOperator mHBlurOperator;
    private MonetOperator mOverlayOperator;
    private b mOverlayRect;
    ArrayList<MonetProcessParams> mParamsList;
    private MonetOperator mResizeOperator;
    private final Object mSync;
    private MonetOperator mVBlurOperator;

    static /* synthetic */ class a {
    }

    private class b {
        float a;
        float b;
        float c;
        float d;
        final /* synthetic */ MonetGaussianBlurVideoOverlayModule e;

        private b(MonetGaussianBlurVideoOverlayModule r1) {
            this.e = r1;
            this.a = 0.0f;
            this.b = 0.0f;
            this.c = 1.0f;
            this.d = 1.0f;
        }

        /* synthetic */ b(MonetGaussianBlurVideoOverlayModule r1, a r2) {
            this(r1);
        }
    }

    static {
        INPUT_DATA = new MonetOperatorData("blur_video_overlay_input", 6408);
    }

    public MonetGaussianBlurVideoOverlayModule() {
        super("GaussianBlurVideoOverlay", INPUT_DATA);
        this.mSync = new Object();
        this.mCropOperator = new MonetImageCropOperator();
        this.mHBlurOperator = new MonetHorizonGaussianBlurOperator();
        this.mVBlurOperator = new MonetVerticalGaussianBlurOperator();
        this.mResizeOperator = new MonetResizeOperator();
        this.mOverlayOperator = new MonetOverlayOperator();
        a r1 = null;
        this.mBlurRect = new b(this, r1);
        this.mOverlayRect = new b(this, r1);
        this.mParamsList = new ArrayList();
        setUpOps();
    }

    private void setUpOps() {
        MonetOperator r0 = this.mCropOperator;
        MonetOperatorData r1 = INPUT_DATA;
        r0.addInput(r1);
        this.mHBlurOperator.addInput(this.mCropOperator.getOutput().get(0));
        this.mVBlurOperator.addInput(this.mHBlurOperator.getOutput().get(0));
        this.mResizeOperator.addInput(this.mVBlurOperator.getOutput().get(0));
        this.mOverlayOperator.addInput(this.mResizeOperator.getOutput().get(0));
        this.mOverlayOperator.addInput(r1);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        ArrayList<MonetOperator> r0 = new ArrayList();
        r0.add(this.mCropOperator);     // Catch: Exception -> L5
        r0.add(this.mHBlurOperator);     // Catch: Exception -> L5
        r0.add(this.mVBlurOperator);     // Catch: Exception -> L5
        r0.add(this.mResizeOperator);     // Catch: Exception -> L5
        r0.add(this.mOverlayOperator);     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetGaussianBlurVideoOverlayModule", "build protocol, ex=" + e.toString());
        goto L7
    }

    MonetProcessParams createMonetParam(MonetOperator r2, String r3, String r4) {
        return new MonetProcessParams(r2.getOpIdentifier(), r3, r4);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public ArrayList<MonetProcessParams> getModuleProcessParams() {
        Object r0 = this.mSync;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mParamsList.size() != 0) goto L9;
        ArrayList<MonetProcessParams> r1 = this.mParamsList;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        ArrayList<MonetProcessParams> r2 = new ArrayList(this.mParamsList);     // Catch: Throwable -> L12
        this.mParamsList.clear();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetGaussianBlurVideoOverlayModule";
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetGaussianBlurVideoOverlayModule
    public void setBlurBackgroundSize(int r5, int r6) {
        Object r0 = this.mSync;
        monitor-enter(r0);
        ArrayList<MonetProcessParams> r1 = this.mParamsList;     // Catch: Throwable -> L11
        MonetOperator r2 = this.mResizeOperator;     // Catch: Throwable -> L11
        r1.add(createMonetParam(r2, "resize_w", Integer.toString(r5)));     // Catch: Throwable -> L11
        ArrayList<MonetProcessParams> r7 = this.mParamsList;     // Catch: Throwable -> L11
        MonetOperator r3 = this.mResizeOperator;     // Catch: Throwable -> L11
        r7.add(createMonetParam(r3, "resize_h", Integer.toString(r6)));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetGaussianBlurVideoOverlayModule
    public void setBlurRect(float r2, float r3, float r4, float r5) {
        b r0 = this.mBlurRect;
        r0.a = r2;
        r0.b = r3;
        r0.c = r4;
        r0.d = r5;
        Object r6 = this.mSync;
        monitor-enter(r6);
        ArrayList<MonetProcessParams> r7 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r8 = this.mCropOperator;     // Catch: Throwable -> L15
        r7.add(createMonetParam(r8, "crop_rect_x", Float.toString(this.mBlurRect.a)));     // Catch: Throwable -> L15
        ArrayList<MonetProcessParams> r9 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r10 = this.mCropOperator;     // Catch: Throwable -> L15
        r9.add(createMonetParam(r10, "crop_rect_y", Float.toString(this.mBlurRect.b)));     // Catch: Throwable -> L15
        ArrayList<MonetProcessParams> r11 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r12 = this.mCropOperator;     // Catch: Throwable -> L15
        r11.add(createMonetParam(r12, "crop_rect_w", Float.toString(this.mBlurRect.c)));     // Catch: Throwable -> L15
        ArrayList<MonetProcessParams> r13 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r14 = this.mCropOperator;     // Catch: Throwable -> L15
        r13.add(createMonetParam(r14, "crop_rect_h", Float.toString(this.mBlurRect.d)));     // Catch: Throwable -> L15
        monitor-exit(r6);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetGaussianBlurVideoOverlayModule
    public void setOverlayRect(float r2, float r3, float r4, float r5) {
        b r0 = this.mOverlayRect;
        r0.a = r2;
        r0.b = r3;
        r0.c = r4;
        r0.d = r5;
        Object r6 = this.mSync;
        monitor-enter(r6);
        ArrayList<MonetProcessParams> r7 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r8 = this.mOverlayOperator;     // Catch: Throwable -> L15
        r7.add(createMonetParam(r8, "overlay_rect_x", Float.toString(this.mOverlayRect.a)));     // Catch: Throwable -> L15
        ArrayList<MonetProcessParams> r9 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r10 = this.mOverlayOperator;     // Catch: Throwable -> L15
        r9.add(createMonetParam(r10, "overlay_rect_y", Float.toString(this.mOverlayRect.b)));     // Catch: Throwable -> L15
        ArrayList<MonetProcessParams> r11 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r12 = this.mOverlayOperator;     // Catch: Throwable -> L15
        r11.add(createMonetParam(r12, "overlay_rect_w", Float.toString(this.mOverlayRect.c)));     // Catch: Throwable -> L15
        ArrayList<MonetProcessParams> r13 = this.mParamsList;     // Catch: Throwable -> L15
        MonetOperator r14 = this.mOverlayOperator;     // Catch: Throwable -> L15
        r13.add(createMonetParam(r14, "overlay_rect_h", Float.toString(this.mOverlayRect.d)));     // Catch: Throwable -> L15
        monitor-exit(r6);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
