package com.yy.hiyo.share.hagoshare.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BigCardData implements CardData {

    @NotNull
    public static final a CREATOR = null;

    @NotNull
    private String buttonText;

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

    @NotNull
    private final String jumpUrl;
    private boolean showButton;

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

    public static final class a implements Parcelable.Creator<BigCardData> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public BigCardData a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new BigCardData(r2);
        }

        @NotNull
        public BigCardData[] b(int r1) {
            return new BigCardData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BigCardData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BigCardData[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a(null);
    }

    public BigCardData(int r15, @NotNull String r16, @NotNull String r17, long r18, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, long r26, @NotNull String r28, boolean r29, @NotNull String r30, @NotNull String r31, @NotNull String r32) {
        Intrinsics.checkNotNullParameter(r16, "type");
        Intrinsics.checkNotNullParameter(r17, "id");
        Intrinsics.checkNotNullParameter(r20, "title");
        Intrinsics.checkNotNullParameter(r21, "subTitle");
        Intrinsics.checkNotNullParameter(r22, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r23, "image");
        Intrinsics.checkNotNullParameter(r24, "jumpUrl");
        Intrinsics.checkNotNullParameter(r25, "input");
        Intrinsics.checkNotNullParameter(r28, "toChannelId");
        Intrinsics.checkNotNullParameter(r30, "buttonText");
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
        this.showButton = r29;
        this.buttonText = r30;
        this.smallUrl = r31;
        this.invitationCode = r32;
    }

    public /* synthetic */ BigCardData(int r23, String r24, String r25, long r26, String r28, String r29, String r30, String r31, String r32, String r33, long r34, String r36, boolean r37, String r38, String r39, String r40, int r41, DefaultConstructorMarker r42) {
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
        boolean r18 = true;
    L23:
        if ((r41 & Segment.SIZE) == 0) goto L25;
        String r19 = "";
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

    public BigCardData(@NotNull Parcel r22) {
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
        if (r22.readByte() == 0) goto L5;
        boolean r17 = true;
    L6:
        String r0 = r22.readString();
        Intrinsics.e(r0);
        String r1 = r22.readString();
        Intrinsics.e(r1);
        String r2 = r22.readString();
        Intrinsics.e(r2);
        this(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, r16, r17, r0, r1, r2);
        return;
    L5:
        r17 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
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

    public final boolean getShowButton() {
        return this.showButton;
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

    public final void setButtonText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.buttonText = r2;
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

    public final void setShowButton(boolean r1) {
        this.showButton = r1;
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
        r3.writeByte(this.showButton ? 1 : 0);
        r3.writeString(this.buttonText);
        r3.writeString(getSmallUrl());
        r3.writeString(getInvitationCode());
    }
}
