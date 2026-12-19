package com.yy.hiyo.login.security.setting;

import com.yy.appbase.account.LoginTypeData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class AccountSecurityData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "bindList")
    @NotNull
    private List<BindItem> bindList;

    @KvoFieldAnnotation(name = "bossConfig")
    @NotNull
    private BossConfig bossConfig;

    @KvoFieldAnnotation(name = "hasBindPhone")
    private boolean hasBindPhone;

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

    public AccountSecurityData() {
        this.bossConfig = new BossConfig();
        this.bindList = r.m();
    }

    @NotNull
    public final List<BindItem> getBindList() {
        return this.bindList;
    }

    @NotNull
    public final BossConfig getBossConfig() {
        return this.bossConfig;
    }

    public final boolean getHasBindPhone() {
        return this.hasBindPhone;
    }

    public final void setBindList(@NotNull List<BindItem> r5) {
        Intrinsics.checkNotNullParameter(r5, "value");
        setValue("bindList", r5);
        Iterator<T> r6 = r5.iterator();
    L3:
        Boolean r1 = null;
        if (r6.hasNext() == false) goto L11;
        Object r0 = r6.next();
        if (((BindItem) r0).getType() != LoginTypeData.PHONE) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L3;
    L12:
        BindItem r3 = (BindItem) r0;
        if (r3 == null) goto L15;
        r1 = Boolean.valueOf(r3.isBound());
    L15:
        setHasBindPhone(com.yy.appbase.extension.a.a(r1));
        return;
    L8:
        r2 = false;
        goto L9
    L11:
        r0 = null;
        goto L12
    }

    public final void setBossConfig(@NotNull BossConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("bossConfig", r2);
    }

    public final void setHasBindPhone(boolean r2) {
        setValue("hasBindPhone", Boolean.valueOf(r2));
    }
}
