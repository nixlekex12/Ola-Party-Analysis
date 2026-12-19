package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RankItem extends AndroidMessage<RankItem, Builder> {
    public static final ProtoAdapter<RankItem> ADAPTER = null;
    public static final Parcelable.Creator<RankItem> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_NICK = "";
    public static final Boolean DEFAULT_ON_SHOW = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VALUE = null;
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean on_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long vid;

    public static final class Builder extends Message.Builder<RankItem, Builder> {
        public String avatar;
        public String nick;
        public boolean on_show;
        public long rank;
        public long uid;
        public long value;
        public long vid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankItem build() {
            return new RankItem(Long.valueOf(this.uid), Long.valueOf(this.vid), this.nick, this.avatar, Long.valueOf(this.value), Long.valueOf(this.rank), Boolean.valueOf(this.on_show), super.buildUnknownFields());
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder on_show(Boolean r1) {
            this.on_show = r1.booleanValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder value(Long r3) {
            this.value = r3.longValue();
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RankItem> r0 = ProtoAdapter.newMessageAdapter(RankItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VID = 0L;
        DEFAULT_VALUE = 0L;
        DEFAULT_RANK = 0L;
        DEFAULT_ON_SHOW = Boolean.FALSE;
    }

    public RankItem(Long r10, Long r11, String r12, String r13, Long r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public RankItem(Long r2, Long r3, String r4, String r5, Long r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.vid = r3;
        this.nick = r4;
        this.avatar = r5;
        this.value = r6;
        this.rank = r7;
        this.on_show = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankItem) == true) goto L8;
        return false;
    L8:
        RankItem r6 = (RankItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.vid, r6.vid) == false) goto L25;
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L25;
        if (Internal.equals(this.value, r6.value) == false) goto L25;
        if (Internal.equals(this.rank, r6.rank) == false) goto L25;
        if (Internal.equals(this.on_show, r6.on_show) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.vid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.value;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.rank;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.on_show;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.vid = this.vid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.value = this.value.longValue();
        r0.rank = this.rank.longValue();
        r0.on_show = this.on_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
