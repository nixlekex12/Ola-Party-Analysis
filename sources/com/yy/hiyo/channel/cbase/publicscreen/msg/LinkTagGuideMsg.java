package com.yy.hiyo.channel.cbase.publicscreen.msg;

import androidx.lifecycle.t;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class LinkTagGuideMsg extends BaseImMsg implements d {

    @NotNull
    private final t<Boolean> isConnected;

    @Nullable
    private TagBean tagBean;

    public LinkTagGuideMsg(@Nullable TagBean r3) {
        final t<Boolean> r0 = new t();
        u.W(new f(r0));
        this.isConnected = r0;
        this.tagBean = r3;
    }

    public LinkTagGuideMsg(@Nullable TagBean r2, @NotNull BaseImMsg r3) {
        Intrinsics.checkNotNullParameter(r3, "imMsg");
        super(r3);
        final t<Boolean> r4 = new t();
        u.W(new f(r4));
        this.isConnected = r4;
        this.tagBean = r2;
    }

    public LinkTagGuideMsg(@Nullable BaseImMsg r2) {
        super(r2);
        final t<Boolean> r3 = new t();
        u.W(new f(r3));
        this.isConnected = r3;
    }

    public static /* synthetic */ void b(t r0) {
        isConnected$lambda$1$lambda$0(r0);
    }

    private static final void isConnected$lambda$1$lambda$0(t r1) {
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        r1.q(Boolean.FALSE);
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    @Nullable
    public final TagBean getTagBean() {
        return this.tagBean;
    }

    @NotNull
    public final t<Boolean> isConnected() {
        return this.isConnected;
    }

    public final void setTagBean(@Nullable TagBean r1) {
        this.tagBean = r1;
    }
}
