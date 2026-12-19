package com.yy.hiyo.share.hagoshare.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SmallCardData implements CardData {

    @NotNull
    public static final a CREATOR = null;

    @NotNull
    private final String content;
    private final long fromUid;

    @NotNull
    private String id;

    @NotNull
    private final String image;

    @NotNull
    private String input;

    @NotNull
    private String invitationCode;
    private boolean isCircleIcon;

    @NotNull
    private String jumpUrl;

    @NotNull
    private String pluginId;

    @NotNull
    private String smallUrl;
    private final int source;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    @NotNull
    private String toChannelId;
    private long toUid;

    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator<SmallCardData> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public SmallCardData a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new SmallCardData(r2);
        }

        @NotNull
        public SmallCardData[] b(int r1) {
            return new SmallCardData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SmallCardData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SmallCardData[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a(null);
    }

    public SmallCardData(int r15, @NotNull String r16, @NotNull String r17, long r18, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, long r26, @NotNull String r28, @NotNull String r29, boolean r30, @NotNull String r31, @NotNull String r32) {
        Intrinsics.checkNotNullParameter(r16, "type");
        Intrinsics.checkNotNullParameter(r17, "id");
        Intrinsics.checkNotNullParameter(r20, "title");
        Intrinsics.checkNotNullParameter(r21, "subTitle");
        Intrinsics.checkNotNullParameter(r22, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r23, "image");
        Intrinsics.checkNotNullParameter(r24, "jumpUrl");
        Intrinsics.checkNotNullParameter(r25, "input");
        Intrinsics.checkNotNullParameter(r28, "toChannelId");
        Intrinsics.checkNotNullParameter(r29, "pluginId");
        Intrinsics.checkNotNullParameter(r31, "smallUrl");
        Intrinsics.checkNotNullParameter(r32, "invitationCode");
        this.source = r15;
        this.type = r16;
        this.id = r17;
        this.fromUid = r18;
        this.title = r20;
        this.subTitle = r21;
        this.content = r22;
        this.image = r23;
        this.jumpUrl = r24;
        this.input = r25;
        this.toUid = r26;
        this.toChannelId = r28;
        this.pluginId = r29;
        this.isCircleIcon = r30;
        this.smallUrl = r31;
        this.invitationCode = r32;
    }

    public /* synthetic */ SmallCardData(int r23, String r24, String r25, long r26, String r28, String r29, String r30, String r31, String r32, String r33, long r34, String r36, String r37, boolean r38, String r39, String r40, int r41, DefaultConstructorMarker r42) {
        if ((r41 & 4) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r41 & 512) == 0) goto L9;
        String r14 = "";
    L11:
        if ((r41 & Segment.SHARE_MINIMUM) == 0) goto L13;
        long r15 = 0;
    L15:
        if ((r41 & 2048) == 0) goto L17;
        String r17 = "";
    L19:
        if ((r41 & 4096) == 0) goto L21;
        String r18 = "";
    L23:
        if ((r41 & Segment.SIZE) == 0) goto L25;
        boolean r19 = false;
    L27:
        if ((r41 & 16384) == 0) goto L29;
        String r20 = "";
    L31:
        if ((r41 & 32768) == 0) goto L33;
        String r21 = "";
    L34:
        this(r23, r24, r6, r26, r28, r29, r30, r31, r32, r14, r15, r17, r18, r19, r20, r21);
        return;
    L33:
        r21 = r40;
        goto L34
    L29:
        r20 = r39;
        goto L31
    L25:
        r19 = r38;
        goto L27
    L21:
        r18 = r37;
        goto L23
    L17:
        r17 = r36;
        goto L19
    L13:
        r15 = r34;
        goto L15
    L9:
        r14 = r33;
        goto L11
    L5:
        r6 = r25;
        goto L7
    }

    public SmallCardData(@NotNull Parcel r22) {
        Intrinsics.checkNotNullParameter(r22, "parcel");
        int r3 = r22.readInt();
        String r4 = r22.readString();
        Intrinsics.e(r4);
        String r5 = r22.readString();
        Intrinsics.e(r5);
        long r6 = r22.readLong();
        String r8 = r22.readString();
        Intrinsics.e(r8);
        String r9 = r22.readString();
        Intrinsics.e(r9);
        String r10 = r22.readString();
        Intrinsics.e(r10);
        String r11 = r22.readString();
        Intrinsics.e(r11);
        String r12 = r22.readString();
        Intrinsics.e(r12);
        String r13 = r22.readString();
        Intrinsics.e(r13);
        long r14 = r22.readLong();
        String r16 = r22.readString();
        Intrinsics.e(r16);
        String r17 = r22.readString();
        Intrinsics.e(r17);
        if (r22.readByte() == 0) goto L5;
        boolean r18 = true;
    L6:
        String r0 = r22.readString();
        Intrinsics.e(r0);
        String r1 = r22.readString();
        Intrinsics.e(r1);
        this(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r0, r1);
        return;
    L5:
        r18 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final long getFromUid() {
        return this.fromUid;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getInput() {
        return this.input;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getInvitationCode() {
        return this.invitationCode;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getPluginId() {
        return this.pluginId;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getSmallUrl() {
        return this.smallUrl;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public int getSource() {
        return this.source;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getToChannelId() {
        return this.toChannelId;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public long getToUid() {
        return this.toUid;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getType() {
        return this.type;
    }

    public final boolean isCircleIcon() {
        return this.isCircleIcon;
    }

    public final void setCircleIcon(boolean r1) {
        this.isCircleIcon = r1;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public void setId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.id = r2;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public void setInput(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.input = r2;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public void setInvitationCode(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.invitationCode = r2;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setPluginId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pluginId = r2;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public void setSmallUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.smallUrl = r2;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public void setToChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.toChannelId = r2;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public void setToUid(long r1) {
        this.toUid = r1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parcel");
        r3.writeInt(getSource());
        r3.writeString(getType());
        r3.writeString(getId());
        r3.writeLong(this.fromUid);
        r3.writeString(this.title);
        r3.writeString(this.subTitle);
        r3.writeString(this.content);
        r3.writeString(this.image);
        r3.writeString(this.jumpUrl);
        r3.writeString(getInput());
        r3.writeLong(getToUid());
        r3.writeString(getToChannelId());
        r3.writeString(this.pluginId);
        r3.writeByte(this.isCircleIcon ? 1 : 0);
        r3.writeString(getSmallUrl());
        r3.writeString(getInvitationCode());
    }
}
