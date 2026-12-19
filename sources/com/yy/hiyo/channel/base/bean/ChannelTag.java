package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.tag.InfoStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelTag {

    @Nullable
    private ArrayList<ChannelTagItem> tags;

    public static final class a implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ ChannelTag a;
        final /* synthetic */ Function1<ChannelTag, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(ChannelTag r1, Function1<? super ChannelTag, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r3) {
            Intrinsics.checkNotNullParameter(r3, "tagBean");
            ChannelTagItem r4 = ChannelTagItem.Companion.a(r3);
            this.a.getFirstTag().setName(r4.getName());
            this.a.getFirstTag().setTagId(r4.getTagId());
            Function1<ChannelTag, Unit> r5 = this.b;
            if (r5 == null) goto L6;
            r5.invoke(this.a);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            Function1<ChannelTag, Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke(this.a);
            return;
        }
    }

    public ChannelTag() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void inflate$default(ChannelTag r0, Function1 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.inflate(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void update$default(ChannelTag r0, ChannelTagItem r1, boolean r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        r0.update(r1, r2, r3);
    }

    private final void updateCache(ChannelTagItem r5) {
        String r1 = r5.getTagId();
        if (r1 == null) goto L23;
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        TagBean r3 = null;
        if (r2 == null) goto L7;
        Boolean r4 = Boolean.valueOf(r2.b(com.yy.hiyo.bbs.base.service.j.class));
    L8:
        if (r4 != null) goto L10;
    L12:
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L17;
        com.yy.hiyo.bbs.base.service.j r0 = (com.yy.hiyo.bbs.base.service.j) r6.U(com.yy.hiyo.bbs.base.service.j.class);
        if (r0 == null) goto L17;
        r3 = r0.oN(r1);
    L17:
        if (r3 != null) goto L19;
        return;
    L19:
        if (r3.getMStatus() == InfoStatus.INFO_STATUS_NORMAL.getValue()) goto L21;
        r5.setTagId("");
        r5.setName("");
        com.yy.base.logger.m.w("ChannelTag", "update invalid tag " + r3, new Object[0]);
        return;
    L21:
        r5.setName(com.yy.base.utils.p1.I(r3.getMText()));
        return;
    L10:
        if (r4.booleanValue() == true) goto L12;
        return;
    L7:
        r4 = null;
        goto L8
    }

    @NotNull
    public final ChannelTagItem getFirstTag() {
        ArrayList<ChannelTagItem> r0 = this.tags;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        if (r0.size() <= 0) goto L9;
        ArrayList<ChannelTagItem> r1 = this.tags;
        Intrinsics.e(r1);
        ChannelTagItem r2 = r1.get(0);
        Intrinsics.checkNotNullExpressionValue(r2, "tags!![0]");
        return r2;
    L9:
        ChannelTagItem r3 = new ChannelTagItem();
        ArrayList<ChannelTagItem> r4 = new ArrayList();
        this.tags = r4;
        Intrinsics.e(r4);
        r4.add(r3);
        return r3;
    }

    @Nullable
    public final ArrayList<ChannelTagItem> getTags() {
        return this.tags;
    }

    public final void inflate(@Nullable Function1<? super ChannelTag, Unit> r4) {
        if (CommonExtensionsKt.k(getFirstTag().getTagId()) == false) goto L20;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.b(com.yy.hiyo.bbs.base.service.j.class));
    L8:
        if (r2 != null) goto L10;
    L12:
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L23;
        com.yy.hiyo.bbs.base.service.j r0 = (com.yy.hiyo.bbs.base.service.j) r3.U(com.yy.hiyo.bbs.base.service.j.class);
        if (r0 == null) goto L24;
        String r5 = getFirstTag().getTagId();
        if (r5 != null) goto L19;
        r5 = "";
    L19:
        r0.Nb(r5, new a(this, r4));
        return;
    L24:
        return;
    L23:
        return;
    L10:
        if (r2.booleanValue() == true) goto L12;
        return;
    L7:
        r2 = null;
        goto L8
    L20:
        if (r4 == null) goto L26;
        r4.invoke(this);
        return;
    }

    public final void setTags(@Nullable ArrayList<ChannelTagItem> r1) {
        this.tags = r1;
    }

    @NotNull
    public String toString() {
        return "ChannelTag " + this.tags;
    }

    public final void update(@NotNull ChannelTagItem r3, boolean r4, @Nullable Function1<? super ChannelTag, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        ChannelTagItem r0 = getFirstTag();
        r0.setName(r3.getName());
        r0.setTagId(r3.getTagId());
        if (CommonExtensionsKt.k(r0.getTagId()) == false) goto L5;
        updateCache(r0);
    L5:
        if (r4 == false) goto L7;
        inflate(r5);
        return;
    L7:
        if (r5 == null) goto L10;
        r5.invoke(this);
    L10:
        if (CommonExtensionsKt.k(r0.getTagId()) == false) goto L22;
        String r6 = r0.getName();
        if (r6 != null) goto L14;
    L17:
        boolean r7 = true;
    L18:
        if (r7 == false) goto L23;
        inflate(null);
        return;
    L23:
        return;
    L14:
        if (r6.length() == 0) goto L17;
        r7 = false;
        goto L18
    }
}
