package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WinAward extends AndroidMessage<WinAward, Builder> {
    public static final ProtoAdapter<WinAward> ADAPTER = null;
    public static final Parcelable.Creator<WinAward> CREATOR = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 1)
    public final ActInfo act_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer rank_type;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardWinner#ADAPTER", tag = 2)
    public final AwardWinner winner;

    public static final class Builder extends Message.Builder<WinAward, Builder> {
        public ActInfo act_info;
        public int rank_type;
        public AwardWinner winner;

        public Builder() {
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WinAward build() {
            return new WinAward(this.act_info, this.winner, Integer.valueOf(this.rank_type), super.buildUnknownFields());
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }

        public Builder winner(AwardWinner r1) {
            this.winner = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WinAward> r0 = ProtoAdapter.newMessageAdapter(WinAward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK_TYPE = 0;
    }

    public WinAward(ActInfo r2, AwardWinner r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public WinAward(ActInfo r2, AwardWinner r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.act_info = r2;
        this.winner = r3;
        this.rank_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WinAward) == true) goto L8;
        return false;
    L8:
        WinAward r6 = (WinAward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L17;
        if (Internal.equals(this.winner, r6.winner) == false) goto L17;
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        ActInfo r2 = this.act_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AwardWinner r6 = this.winner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.rank_type;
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
        r0.act_info = this.act_info;
        r0.winner = this.winner;
        r0.rank_type = this.rank_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
