package net.ihago.money.api.throwthunder;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPgInfoRes extends AndroidMessage<GetPgInfoRes, Builder> {
    public static final ProtoAdapter<GetPgInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPgInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.throwthunder.Rank#ADAPTER", tag = 12)
    public final Rank platform_rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.throwthunder.Rank#ADAPTER", tag = 11)
    public final Rank room_rank;

    @WireField(adapter = "net.ihago.money.api.throwthunder.ThunderUser#ADAPTER", tag = 10)
    public final ThunderUser user;

    public static final class Builder extends Message.Builder<GetPgInfoRes, Builder> {
        public Rank platform_rank;
        public Result result;
        public Rank room_rank;
        public ThunderUser user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPgInfoRes build() {
            return new GetPgInfoRes(this.result, this.user, this.room_rank, this.platform_rank, super.buildUnknownFields());
        }

        public Builder platform_rank(Rank r1) {
            this.platform_rank = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_rank(Rank r1) {
            this.room_rank = r1;
            return this;
        }

        public Builder user(ThunderUser r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPgInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPgInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPgInfoRes(Result r7, ThunderUser r8, Rank r9, Rank r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPgInfoRes(Result r2, ThunderUser r3, Rank r4, Rank r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.user = r3;
        this.room_rank = r4;
        this.platform_rank = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPgInfoRes) == true) goto L8;
        return false;
    L8:
        GetPgInfoRes r6 = (GetPgInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (Internal.equals(this.room_rank, r6.room_rank) == false) goto L19;
        if (Internal.equals(this.platform_rank, r6.platform_rank) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ThunderUser r6 = this.user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Rank r9 = this.room_rank;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Rank r12 = this.platform_rank;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.user = this.user;
        r0.room_rank = this.room_rank;
        r0.platform_rank = this.platform_rank;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
