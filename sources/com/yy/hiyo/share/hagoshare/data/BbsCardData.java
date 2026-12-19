package com.yy.hiyo.share.hagoshare.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BbsCardData implements CardData {

    @NotNull
    public static final a CREATOR = null;

    @NotNull
    private final String content;

    @NotNull
    private String extra;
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
    private final String jumpUrl;

    @NotNull
    private String pluginId;

    @NotNull
    private String reverse;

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

    public static final class a implements Parcelable.Creator<BbsCardData> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public BbsCardData a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new BbsCardData(r2);
        }

        @NotNull
        public BbsCardData[] b(int r1) {
            return new BbsCardData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BbsCardData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BbsCardData[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a(null);
    }

    public BbsCardData(int r17, @NotNull String r18, @NotNull String r19, long r20, @NotNull String r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, @NotNull String r26, @NotNull String r27, long r28, @NotNull String r30, @NotNull String r31, boolean r32, @NotNull String r33, @NotNull String r34, @NotNull String r35, @NotNull String r36) {
        Intrinsics.checkNotNullParameter(r18, "type");
        Intrinsics.checkNotNullParameter(r19, "id");
        Intrinsics.checkNotNullParameter(r22, "title");
        Intrinsics.checkNotNullParameter(r23, "subTitle");
        Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r25, "image");
        Intrinsics.checkNotNullParameter(r26, "jumpUrl");
        Intrinsics.checkNotNullParameter(r27, "input");
        Intrinsics.checkNotNullParameter(r30, "toChannelId");
        Intrinsics.checkNotNullParameter(r31, "pluginId");
        Intrinsics.checkNotNullParameter(r33, "smallUrl");
        Intrinsics.checkNotNullParameter(r34, "extra");
        Intrinsics.checkNotNullParameter(r35, "reverse");
        Intrinsics.checkNotNullParameter(r36, "invitationCode");
        this.source = r17;
        this.type = r18;
        this.id = r19;
        this.fromUid = r20;
        this.title = r22;
        this.subTitle = r23;
        this.content = r24;
        this.image = r25;
        this.jumpUrl = r26;
        this.input = r27;
        this.toUid = r28;
        this.toChannelId = r30;
        this.pluginId = r31;
        this.isCircleIcon = r32;
        this.smallUrl = r33;
        this.extra = r34;
        this.reverse = r35;
        this.invitationCode = r36;
    }

    public /* synthetic */ BbsCardData(int r25, String r26, String r27, long r28, String r30, String r31, String r32, String r33, String r34, String r35, long r36, String r38, String r39, boolean r40, String r41, String r42, String r43, String r44, int r45, DefaultConstructorMarker r46) {
        if ((r45 & 4) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r45 & 512) == 0) goto L9;
        String r14 = "";
    L11:
        if ((r45 & Segment.SHARE_MINIMUM) == 0) goto L13;
        long r15 = 0;
    L15:
        if ((r45 & 2048) == 0) goto L17;
        String r17 = "";
    L19:
        if ((r45 & 4096) == 0) goto L21;
        String r18 = "";
    L23:
        if ((r45 & Segment.SIZE) == 0) goto L25;
        boolean r19 = false;
    L27:
        if ((r45 & 16384) == 0) goto L29;
        String r20 = "";
    L31:
        if ((32768 & r45) == 0) goto L33;
        String r21 = "";
    L35:
        if ((65536 & r45) == 0) goto L37;
        String r22 = "";
    L39:
        if ((r45 & 131072) == 0) goto L41;
        String r23 = "";
    L42:
        this(r25, r26, r6, r28, r30, r31, r32, r33, r34, r14, r15, r17, r18, r19, r20, r21, r22, r23);
        return;
    L41:
        r23 = r44;
        goto L42
    L37:
        r22 = r43;
        goto L39
    L33:
        r21 = r42;
        goto L35
    L29:
        r20 = r41;
        goto L31
    L25:
        r19 = r40;
        goto L27
    L21:
        r18 = r39;
        goto L23
    L17:
        r17 = r38;
        goto L19
    L13:
        r15 = r36;
        goto L15
    L9:
        r14 = r35;
        goto L11
    L5:
        r6 = r27;
        goto L7
    }

    public BbsCardData(@NotNull Parcel r24) {
        Intrinsics.checkNotNullParameter(r24, "parcel");
        int r3 = r24.readInt();
        String r4 = r24.readString();
        Intrinsics.e(r4);
        String r5 = r24.readString();
        Intrinsics.e(r5);
        long r6 = r24.readLong();
        String r8 = r24.readString();
        Intrinsics.e(r8);
        String r9 = r24.readString();
        Intrinsics.e(r9);
        String r10 = r24.readString();
        Intrinsics.e(r10);
        String r11 = r24.readString();
        Intrinsics.e(r11);
        String r12 = r24.readString();
        Intrinsics.e(r12);
        String r13 = r24.readString();
        Intrinsics.e(r13);
        long r14 = r24.readLong();
        String r16 = r24.readString();
        Intrinsics.e(r16);
        String r17 = r24.readString();
        Intrinsics.e(r17);
        if (r24.readByte() == 0) goto L5;
        boolean r18 = true;
    L6:
        String r0 = r24.readString();
        Intrinsics.e(r0);
        String r1 = r24.readString();
        Intrinsics.e(r1);
        String r2 = r24.readString();
        Intrinsics.e(r2);
        String r7 = r24.readString();
        Intrinsics.e(r7);
        this(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r0, r1, r2, r7);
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

    @NotNull
    public final String getExtra() {
        return this.extra;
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

    @NotNull
    public final String getReverse() {
        return this.reverse;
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

    public final void setExtra(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extra = r2;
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

    public final void setPluginId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pluginId = r2;
    }

    public final void setReverse(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.reverse = r2;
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
        r3.writeString(this.extra);
        r3.writeString(this.reverse);
        r3.writeString(getInvitationCode());
    }
}
