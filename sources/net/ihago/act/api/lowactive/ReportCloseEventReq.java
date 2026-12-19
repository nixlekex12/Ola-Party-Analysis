package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportCloseEventReq extends AndroidMessage<ReportCloseEventReq, Builder> {
    public static final ProtoAdapter<ReportCloseEventReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportCloseEventReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final EStrategy DEFAULT_STRATEGY = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _strategy_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_id;

    @WireField(adapter = "net.ihago.act.api.lowactive.EStrategy#ADAPTER", tag = 2)
    public final EStrategy strategy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ReportCloseEventReq, Builder> {
        private int _strategy_value;
        public String game_id;
        public EStrategy strategy;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._strategy_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportCloseEventReq build() {
            return new ReportCloseEventReq(Long.valueOf(this.uid), this.strategy, this._strategy_value, this.game_id, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder strategy(EStrategy r2) {
            this.strategy = r2;
            if (r2 == EStrategy.UNRECOGNIZED) goto L5;
            this._strategy_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportCloseEventReq> r0 = ProtoAdapter.newMessageAdapter(ReportCloseEventReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_STRATEGY = EStrategy.EStrategy_Unknown;
    }

    public ReportCloseEventReq(Long r7, EStrategy r8, int r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ReportCloseEventReq(Long r2, EStrategy r3, int r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_STRATEGY.getValue();
        this.uid = r2;
        this.strategy = r3;
        this._strategy_value = r4;
        this.game_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportCloseEventReq) == true) goto L8;
        return false;
    L8:
        ReportCloseEventReq r6 = (ReportCloseEventReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.strategy, r6.strategy) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._strategy_value), Integer.valueOf(r6._strategy_value)) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        return true;
    }

    public final int getStrategyValue() {
        return this._strategy_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EStrategy r6 = this.strategy;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._strategy_value) * 37;
        String r9 = this.game_id;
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
        r0.uid = this.uid.longValue();
        r0.strategy = this.strategy;
        Builder.access$002(r0, this._strategy_value);
        r0.game_id = this.game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
