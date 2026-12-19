package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.bbs.base.bean.TagBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.tag.InfoStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelTagItem {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String name;

    @Nullable
    private String tagId;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final ChannelTagItem a(@Nullable TagBean r4) {
            ChannelTagItem r0 = new ChannelTagItem();
            if (r4 != null) goto L5;
        L7:
            return r0;
        L5:
            if (r4.getMStatus() != InfoStatus.INFO_STATUS_NORMAL.getValue()) goto L7;
            r0.setTagId(com.yy.base.utils.p1.I(r4.getMId()));
            r0.setName(com.yy.base.utils.p1.I(r4.getMText()));
            goto L7
        }
    }

    static {
        Companion = new a(null);
    }

    public ChannelTagItem() {
        this.tagId = "";
        this.name = "";
    }

    public ChannelTagItem(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.tagId = "";
        this.name = "";
        setTagId(com.yy.base.utils.p1.I(r2));
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getTagId() {
        return this.tagId;
    }

    public final void setName(@Nullable String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.name = r1;
    }

    public final void setTagId(@Nullable String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.tagId = r1;
    }

    @NotNull
    public String toString() {
        return "ChannelTagItem{tagId='" + this.tagId + "', name='" + this.name + "'}";
    }
}
