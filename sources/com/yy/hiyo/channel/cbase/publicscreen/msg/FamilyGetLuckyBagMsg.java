package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyGetLuckyBagMsg extends BaseImMsg {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "alreadyReceived")
    private boolean alreadyReceived;

    @KvoFieldAnnotation(name = "bagId")
    @NotNull
    private String bagId;

    @KvoFieldAnnotation(name = "remainAmount")
    private long remainAmount;

    @KvoFieldAnnotation(name = "totalAmount")
    private long totalAmount;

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

    public FamilyGetLuckyBagMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsg");
        super(r2);
        this.bagId = "";
    }

    public final boolean getAlreadyReceived() {
        return this.alreadyReceived;
    }

    @NotNull
    public final String getBagId() {
        return this.bagId;
    }

    public final long getRemainAmount() {
        return this.remainAmount;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final long getTotalAmount() {
        return this.totalAmount;
    }

    public final void setAlreadyReceived(boolean r2) {
        setValue("alreadyReceived", Boolean.valueOf(r2));
    }

    public final void setBagId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("bagId", r2);
    }

    public final void setRemainAmount(long r1) {
        setValue("remainAmount", Long.valueOf(r1));
    }

    public final void setTotalAmount(long r1) {
        setValue("totalAmount", Long.valueOf(r1));
    }
}
