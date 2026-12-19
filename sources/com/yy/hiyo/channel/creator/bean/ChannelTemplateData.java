package com.yy.hiyo.channel.creator.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class ChannelTemplateData {

    @NotNull
    private final String description;

    @NotNull
    private final String dialogDesc;

    @NotNull
    private final String dialogTitle;

    @NotNull
    private final String icon;

    @NotNull
    private final String id;

    @NotNull
    private final List<ChannelTemplatePartyData> partyList;

    @NotNull
    private final String title;

    public ChannelTemplateData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ChannelTemplateData(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull List<ChannelTemplatePartyData> r8) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r4, "title");
        Intrinsics.checkNotNullParameter(r5, "description");
        Intrinsics.checkNotNullParameter(r6, "dialogTitle");
        Intrinsics.checkNotNullParameter(r7, "dialogDesc");
        Intrinsics.checkNotNullParameter(r8, "partyList");
        this.id = r2;
        this.icon = r3;
        this.title = r4;
        this.description = r5;
        this.dialogTitle = r6;
        this.dialogDesc = r7;
        this.partyList = r8;
    }

    public /* synthetic */ ChannelTemplateData(String r6, String r7, String r8, String r9, String r10, String r11, List r12, int r13, DefaultConstructorMarker r14) {
        String r0 = "";
        if ((r13 & 1) == 0) goto L5;
        String r15 = "";
    L7:
        if ((r13 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r13 & 4) == 0) goto L13;
        String r2 = "";
    L15:
        if ((r13 & 8) == 0) goto L17;
        String r3 = "";
    L19:
        if ((r13 & 16) == 0) goto L21;
        String r4 = "";
    L23:
        if ((r13 & 32) != 0) goto L27;
        r0 = r11;
    L27:
        if ((r13 & 64) == 0) goto L29;
        r12 = r.m();
    L29:
        List r16 = r12;
        this(r15, r1, r2, r3, r4, r0, r16);
        return;
    L21:
        r4 = r10;
        goto L23
    L17:
        r3 = r9;
        goto L19
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r15 = r6;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelTemplateData copy$default(ChannelTemplateData r5, String r6, String r7, String r8, String r9, String r10, String r11, List r12, int r13, Object r14) {
        if ((r13 & 1) == 0) goto L6;
        r6 = r5.id;
    L6:
        if ((r13 & 2) == 0) goto L8;
        r7 = r5.icon;
    L8:
        String r15 = r7;
        if ((r13 & 4) == 0) goto L11;
        r8 = r5.title;
    L11:
        String r0 = r8;
        if ((r13 & 8) == 0) goto L14;
        r9 = r5.description;
    L14:
        String r1 = r9;
        if ((r13 & 16) == 0) goto L17;
        r10 = r5.dialogTitle;
    L17:
        String r2 = r10;
        if ((r13 & 32) == 0) goto L20;
        r11 = r5.dialogDesc;
    L20:
        String r3 = r11;
        if ((r13 & 64) == 0) goto L23;
        r12 = r5.partyList;
    L23:
        String r16 = r6;
        return r5.copy(r16, r15, r0, r1, r2, r3, r12);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.icon;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.description;
    }

    @NotNull
    public final String component5() {
        return this.dialogTitle;
    }

    @NotNull
    public final String component6() {
        return this.dialogDesc;
    }

    @NotNull
    public final List<ChannelTemplatePartyData> component7() {
        return this.partyList;
    }

    @NotNull
    public final ChannelTemplateData copy(@NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14, @NotNull String r15, @NotNull List<ChannelTemplatePartyData> r16) {
        Intrinsics.checkNotNullParameter(r10, "id");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r12, "title");
        Intrinsics.checkNotNullParameter(r13, "description");
        Intrinsics.checkNotNullParameter(r14, "dialogTitle");
        Intrinsics.checkNotNullParameter(r15, "dialogDesc");
        Intrinsics.checkNotNullParameter(r16, "partyList");
        return new ChannelTemplateData(r10, r11, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelTemplateData) == true) goto L8;
        return false;
    L8:
        ChannelTemplateData r6 = (ChannelTemplateData) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.icon, r6.icon) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.title, r6.title) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.description, r6.description) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.dialogTitle, r6.dialogTitle) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.dialogDesc, r6.dialogDesc) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.partyList, r6.partyList) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDialogDesc() {
        return this.dialogDesc;
    }

    @NotNull
    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ChannelTemplatePartyData> getPartyList() {
        return this.partyList;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.icon.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.dialogTitle.hashCode()) * 31) + this.dialogDesc.hashCode()) * 31) + this.partyList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChannelTemplateData(id=" + this.id + ", icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + ", dialogTitle=" + this.dialogTitle + ", dialogDesc=" + this.dialogDesc + ", partyList=" + this.partyList + ')';
    }
}
