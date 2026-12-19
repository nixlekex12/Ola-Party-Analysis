package net.ihago.game.api.recommend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelInfo extends AndroidMessage<ChannelInfo, Builder> {
    public static final ProtoAdapter<ChannelInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChannelInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CNAME = "";
    public static final String DEFAULT_CURL = "";
    public static final String DEFAULT_GID = "";
    public static final Boolean DEFAULT_ISLIVE = null;
    public static final Long DEFAULT_MODE = null;
    public static final String DEFAULT_NICK_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    public static final Long DEFAULT_PLAYER_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String curl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean isLive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long player_num;

    public static final class Builder extends Message.Builder<ChannelInfo, Builder> {
        public String cid;
        public String cname;
        public String curl;
        public String gid;
        public boolean isLive;
        public long mode;
        public String nick_name;
        public long owner;
        public long player_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelInfo build() {
            return new ChannelInfo(this.cid, Long.valueOf(this.owner), this.nick_name, this.cname, this.curl, Long.valueOf(this.player_num), Long.valueOf(this.mode), this.gid, Boolean.valueOf(this.isLive), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cname(String r1) {
            this.cname = r1;
            return this;
        }

        public Builder curl(String r1) {
            this.curl = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder isLive(Boolean r1) {
            this.isLive = r1.booleanValue();
            return this;
        }

        public Builder mode(Long r3) {
            this.mode = r3.longValue();
            return this;
        }

        public Builder nick_name(String r1) {
            this.nick_name = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder player_num(Long r3) {
            this.player_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelInfo> r0 = ProtoAdapter.newMessageAdapter(ChannelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_PLAYER_NUM = 0L;
        DEFAULT_MODE = 0L;
        DEFAULT_ISLIVE = Boolean.FALSE;
    }

    public ChannelInfo(String r12, Long r13, String r14, String r15, String r16, Long r17, Long r18, String r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ChannelInfo(String r2, Long r3, String r4, String r5, String r6, Long r7, Long r8, String r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.cid = r2;
        this.owner = r3;
        this.nick_name = r4;
        this.cname = r5;
        this.curl = r6;
        this.player_num = r7;
        this.mode = r8;
        this.gid = r9;
        this.isLive = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelInfo) == true) goto L8;
        return false;
    L8:
        ChannelInfo r6 = (ChannelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.owner, r6.owner) == false) goto L29;
        if (Internal.equals(this.nick_name, r6.nick_name) == false) goto L29;
        if (Internal.equals(this.cname, r6.cname) == false) goto L29;
        if (Internal.equals(this.curl, r6.curl) == false) goto L29;
        if (Internal.equals(this.player_num, r6.player_num) == false) goto L29;
        if (Internal.equals(this.mode, r6.mode) == false) goto L29;
        if (Internal.equals(this.gid, r6.gid) == false) goto L29;
        if (Internal.equals(this.isLive, r6.isLive) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cname;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.curl;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.player_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.mode;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.gid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.isLive;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.owner = this.owner.longValue();
        r0.nick_name = this.nick_name;
        r0.cname = this.cname;
        r0.curl = this.curl;
        r0.player_num = this.player_num.longValue();
        r0.mode = this.mode.longValue();
        r0.gid = this.gid;
        r0.isLive = this.isLive.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
