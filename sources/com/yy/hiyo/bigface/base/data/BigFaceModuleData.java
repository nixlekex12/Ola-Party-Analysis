package com.yy.hiyo.bigface.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class BigFaceModuleData extends e {

    @NotNull
    public static final a Companion = null;
    private long curServiceTime;
    private long currentLocalTimeMillis;

    @KvoFieldAnnotation(name = "bigface_tab_list")
    @NotNull
    private List<BigFaceTabInfoBean> mBigFaceTabInfo;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public BigFaceModuleData() {
        this.mBigFaceTabInfo = new ArrayList();
    }

    public final long getCurServiceTime() {
        return this.curServiceTime;
    }

    public final long getCurrentLocalTimeMillis() {
        return this.currentLocalTimeMillis;
    }

    @NotNull
    public final List<BigFaceTabInfoBean> getMBigFaceTabInfo() {
        return this.mBigFaceTabInfo;
    }

    public final void setCurServiceTime(long r1) {
        this.curServiceTime = r1;
    }

    public final void setCurrentLocalTimeMillis(long r1) {
        this.currentLocalTimeMillis = r1;
    }

    public final void setMBigFaceTabInfo(@NotNull List<BigFaceTabInfoBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("bigface_tab_list", r2);
    }
}
