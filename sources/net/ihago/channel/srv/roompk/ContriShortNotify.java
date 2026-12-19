package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ContriShortNotify extends AndroidMessage<ContriShortNotify, Builder> {
    public static final ProtoAdapter<ContriShortNotify> ADAPTER = null;
    public static final Parcelable.Creator<ContriShortNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_GIFT_PK_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "net.ihago.channel.srv.roompk.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RankItem> contri_ranks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long gift_pk_value;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final biz.UserInfo gift_user;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<biz.UserInfo> joins;

    public static final class Builder extends Message.Builder<ContriShortNotify, Builder> {
        public String cid;
        public List<RankItem> contri_ranks;
        public long gift_pk_value;
        public biz.UserInfo gift_user;
        public List<biz.UserInfo> joins;

        public Builder() {
            this.contri_ranks = Internal.newMutableList();
            this.joins = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ContriShortNotify build() {
            return new ContriShortNotify(this.cid, this.contri_ranks, this.joins, this.gift_user, Long.valueOf(this.gift_pk_value), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder contri_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contri_ranks = r1;
            return this;
        }

        public Builder gift_pk_value(Long r3) {
            this.gift_pk_value = r3.longValue();
            return this;
        }

        public Builder gift_user(biz.UserInfo r1) {
            this.gift_user = r1;
            return this;
        }

        public Builder joins(List<biz.UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.joins = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ContriShortNotify> r0 = ProtoAdapter.newMessageAdapter(ContriShortNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_PK_VALUE = 0L;
    }

    public ContriShortNotify(String r8, List<RankItem> r9, List<biz.UserInfo> r10, biz.UserInfo r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ContriShortNotify(String r2, List<RankItem> r3, List<biz.UserInfo> r4, biz.UserInfo r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.contri_ranks = Internal.immutableCopyOf("contri_ranks", r3);
        this.joins = Internal.immutableCopyOf("joins", r4);
        this.gift_user = r5;
        this.gift_pk_value = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ContriShortNotify) == true) goto L8;
        return false;
    L8:
        ContriShortNotify r6 = (ContriShortNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (this.contri_ranks.equals(r6.contri_ranks) == false) goto L21;
        if (this.joins.equals(r6.joins) == false) goto L21;
        if (Internal.equals(this.gift_user, r6.gift_user) == false) goto L21;
        if (Internal.equals(this.gift_pk_value, r6.gift_pk_value) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.contri_ranks.hashCode()) * 37) + this.joins.hashCode()) * 37;
        biz.UserInfo r6 = this.gift_user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gift_pk_value;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.contri_ranks = Internal.copyOf(this.contri_ranks);
        r0.joins = Internal.copyOf(this.joins);
        r0.gift_user = this.gift_user;
        r0.gift_pk_value = this.gift_pk_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
