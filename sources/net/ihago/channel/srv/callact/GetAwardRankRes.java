package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAwardRankRes extends AndroidMessage<GetAwardRankRes, Builder> {
    public static final ProtoAdapter<GetAwardRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAwardRankRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardWinner#ADAPTER", tag = 11)
    public final AwardWinner self;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardWinner#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<AwardWinner> winners;

    public static final class Builder extends Message.Builder<GetAwardRankRes, Builder> {
        public Page page;
        public Result result;
        public AwardWinner self;
        public List<AwardWinner> winners;

        public Builder() {
            this.winners = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAwardRankRes build() {
            return new GetAwardRankRes(this.result, this.page, this.winners, this.self, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder self(AwardWinner r1) {
            this.self = r1;
            return this;
        }

        public Builder winners(List<AwardWinner> r1) {
            Internal.checkElementsNotNull(r1);
            this.winners = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAwardRankRes> r0 = ProtoAdapter.newMessageAdapter(GetAwardRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAwardRankRes(Result r7, Page r8, List<AwardWinner> r9, AwardWinner r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAwardRankRes(Result r2, Page r3, List<AwardWinner> r4, AwardWinner r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.winners = Internal.immutableCopyOf("winners", r4);
        this.self = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAwardRankRes) == true) goto L8;
        return false;
    L8:
        GetAwardRankRes r6 = (GetAwardRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.winners.equals(r6.winners) == false) goto L19;
        if (Internal.equals(this.self, r6.self) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.winners.hashCode()) * 37;
        AwardWinner r9 = this.self;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.winners = Internal.copyOf(this.winners);
        r0.self = this.self;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
