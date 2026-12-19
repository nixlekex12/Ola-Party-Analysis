package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GangupRoomInfo extends AndroidMessage<GangupRoomInfo, Builder> {
    public static final ProtoAdapter<GangupRoomInfo> ADAPTER = null;
    public static final Parcelable.Creator<GangupRoomInfo> CREATOR = null;
    public static final String DEFAULT_CONVENE_INFO = "";
    public static final Integer DEFAULT_DAN = null;
    public static final Long DEFAULT_GROUP_NUM = null;
    public static final String DEFAULT_RANK_TITLE = "";
    public static final String DEFAULT_TITLE = "";
    public static final String DEFAULT_WANNA = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String convene_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    @Deprecated
    public final Integer dan;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long group_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String rank_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String wanna;

    public static final class Builder extends Message.Builder<GangupRoomInfo, Builder> {
        public String convene_info;
        public int dan;
        public long group_num;
        public String rank_title;
        public String title;
        public String wanna;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GangupRoomInfo build() {
            return new GangupRoomInfo(Integer.valueOf(this.dan), this.wanna, this.rank_title, this.convene_info, Long.valueOf(this.group_num), this.title, super.buildUnknownFields());
        }

        public Builder convene_info(String r1) {
            this.convene_info = r1;
            return this;
        }

        @Deprecated
        public Builder dan(Integer r1) {
            this.dan = r1.intValue();
            return this;
        }

        public Builder group_num(Long r3) {
            this.group_num = r3.longValue();
            return this;
        }

        public Builder rank_title(String r1) {
            this.rank_title = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder wanna(String r1) {
            this.wanna = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GangupRoomInfo> r0 = ProtoAdapter.newMessageAdapter(GangupRoomInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DAN = 0;
        DEFAULT_GROUP_NUM = 0L;
    }

    public GangupRoomInfo(Integer r9, String r10, String r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GangupRoomInfo(Integer r2, String r3, String r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.dan = r2;
        this.wanna = r3;
        this.rank_title = r4;
        this.convene_info = r5;
        this.group_num = r6;
        this.title = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GangupRoomInfo) == true) goto L8;
        return false;
    L8:
        GangupRoomInfo r6 = (GangupRoomInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.dan, r6.dan) == false) goto L23;
        if (Internal.equals(this.wanna, r6.wanna) == false) goto L23;
        if (Internal.equals(this.rank_title, r6.rank_title) == false) goto L23;
        if (Internal.equals(this.convene_info, r6.convene_info) == false) goto L23;
        if (Internal.equals(this.group_num, r6.group_num) == false) goto L23;
        if (Internal.equals(this.title, r6.title) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.dan;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.wanna;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.rank_title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.convene_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.group_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.title;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.dan = this.dan.intValue();
        r0.wanna = this.wanna;
        r0.rank_title = this.rank_title;
        r0.convene_info = this.convene_info;
        r0.group_num = this.group_num.longValue();
        r0.title = this.title;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
