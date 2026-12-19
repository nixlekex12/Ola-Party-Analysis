package com.yy.hiyo.channel.plugins.general.party.entrance;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@SourceDebugExtension
public final class k extends YYConstraintLayout {

    @NotNull
    public static final a i = null;
    private final boolean d;

    @Nullable
    private b f;
    private boolean g;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
    }

    static {
        i = new a(null);
    }

    @Nullable
    public final b getMListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3() {
        throw null;
    }

    public final void s3(boolean r2) {
        if (this.d == false) goto L5;
        return;
    L5:
        this.h = r2;
        throw null;
    }

    public final void setMListener(@Nullable b r1) {
        this.f = r1;
    }

    public final void setOnViewEventListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "l");
        this.f = r2;
    }

    public final void t3() {
        throw null;
    }

    public final void u3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        if (this.d == false) goto L5;
        return;
    L5:
        this.g = true;
        com.yy.weight.a r3 = com.yy.weight.a.a;
        throw null;
    }
}
