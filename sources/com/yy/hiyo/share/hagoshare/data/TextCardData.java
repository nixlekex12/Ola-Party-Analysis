package com.yy.hiyo.share.hagoshare.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
public final class TextCardData implements CardData {

    @NotNull
    public static final a CREATOR = null;

    @NotNull
    private final String content;

    @NotNull
    private String id;

    @NotNull
    private String input;

    @NotNull
    private String invitationCode;

    @NotNull
    private String smallUrl;
    private final int source;

    @NotNull
    private String toChannelId;
    private long toUid;

    @NotNull
    private final String type;

    public static final class a implements Parcelable.Creator<TextCardData> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public TextCardData a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new TextCardData(r2);
        }

        @NotNull
        public TextCardData[] b(int r1) {
            return new TextCardData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ TextCardData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ TextCardData[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a(null);
    }

    public TextCardData(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r8, "toChannelId");
        Intrinsics.checkNotNullParameter(r9, "input");
        Intrinsics.checkNotNullParameter(r10, "smallUrl");
        Intrinsics.checkNotNullParameter(r11, "invitationCode");
        this.source = r2;
        this.type = r3;
        this.id = r4;
        this.content = r5;
        this.toUid = r6;
        this.toChannelId = r8;
        this.input = r9;
        this.smallUrl = r10;
        this.invitationCode = r11;
    }

    public /* synthetic */ TextCardData(int r15, String r16, String r17, String r18, long r19, String r21, String r22, String r23, String r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & 4) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r25 & 16) == 0) goto L9;
        long r8 = 0;
    L11:
        if ((r25 & 32) == 0) goto L13;
        String r10 = "";
    L15:
        if ((r25 & 64) == 0) goto L17;
        String r11 = "";
    L19:
        if ((r25 & TJ.FLAG_FORCESSE3) == 0) goto L21;
        String r12 = "";
    L23:
        if ((r25 & 256) == 0) goto L25;
        String r13 = "";
    L26:
        this(r15, r16, r6, r18, r8, r10, r11, r12, r13);
        return;
    L25:
        r13 = r24;
        goto L26
    L21:
        r12 = r23;
        goto L23
    L17:
        r11 = r22;
        goto L19
    L13:
        r10 = r21;
        goto L15
    L9:
        r8 = r19;
        goto L11
    L5:
        r6 = r17;
        goto L7
    }

    public TextCardData(@NotNull Parcel r13) {
        Intrinsics.checkNotNullParameter(r13, "parcel");
        int r2 = r13.readInt();
        String r3 = r13.readString();
        Intrinsics.e(r3);
        String r4 = r13.readString();
        Intrinsics.e(r4);
        String r5 = r13.readString();
        Intrinsics.e(r5);
        long r6 = r13.readLong();
        String r8 = r13.readString();
        Intrinsics.e(r8);
        String r9 = r13.readString();
        Intrinsics.e(r9);
        String r10 = r13.readString();
        Intrinsics.e(r10);
        String r11 = r13.readString();
        Intrinsics.e(r11);
        this(r2, r3, r4, r5, r6, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getId() {
        return this.id;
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

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    @NotNull
    public String getSmallUrl() {
        return this.smallUrl;
    }

    @Override // com.yy.hiyo.share.hagoshare.data.CardData
    public int getSource() {
        return this.source;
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
        r3.writeString(this.content);
        r3.writeLong(getToUid());
        r3.writeString(getToChannelId());
        r3.writeString(getInput());
        r3.writeString(getSmallUrl());
        r3.writeString(getInvitationCode());
    }
}
