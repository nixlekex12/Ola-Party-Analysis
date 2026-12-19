package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuildTurnoverExpandReq extends AndroidMessage<BuildTurnoverExpandReq, Builder> {
    public static final ProtoAdapter<BuildTurnoverExpandReq> ADAPTER = null;
    public static final Parcelable.Creator<BuildTurnoverExpandReq> CREATOR = null;
    public static final String DEFAULT_SEQ_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<BuildTurnoverExpandReq, Builder> {
        public Reward reward;
        public String seq_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuildTurnoverExpandReq build() {
            return new BuildTurnoverExpandReq(Long.valueOf(this.uid), this.seq_id, this.reward, super.buildUnknownFields());
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BuildTurnoverExpandReq> r0 = ProtoAdapter.newMessageAdapter(BuildTurnoverExpandReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public BuildTurnoverExpandReq(Long r2, String r3, Reward r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BuildTurnoverExpandReq(Long r2, String r3, Reward r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.seq_id = r3;
        this.reward = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuildTurnoverExpandReq) == true) goto L8;
        return false;
    L8:
        BuildTurnoverExpandReq r6 = (BuildTurnoverExpandReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L17;
        if (Internal.equals(this.reward, r6.reward) == false) goto L17;
        return true;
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
        String r6 = this.seq_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.reward;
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
        r0.seq_id = this.seq_id;
        r0.reward = this.reward;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
