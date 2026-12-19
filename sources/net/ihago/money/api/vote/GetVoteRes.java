package net.ihago.money.api.vote;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetVoteRes extends AndroidMessage<GetVoteRes, Builder> {
    public static final ProtoAdapter<GetVoteRes> ADAPTER = null;
    public static final Parcelable.Creator<GetVoteRes> CREATOR = null;
    public static final Boolean DEFAULT_SELECTED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.vote.VoteItem#ADAPTER", tag = 10)
    public final VoteItem info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> pick_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean selected;

    public static final class Builder extends Message.Builder<GetVoteRes, Builder> {
        public VoteItem info;
        public List<Long> pick_list;
        public Result result;
        public boolean selected;

        public Builder() {
            this.pick_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetVoteRes build() {
            return new GetVoteRes(this.result, this.info, Boolean.valueOf(this.selected), this.pick_list, super.buildUnknownFields());
        }

        public Builder info(VoteItem r1) {
            this.info = r1;
            return this;
        }

        public Builder pick_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.pick_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder selected(Boolean r1) {
            this.selected = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetVoteRes> r0 = ProtoAdapter.newMessageAdapter(GetVoteRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SELECTED = Boolean.FALSE;
    }

    public GetVoteRes(Result r7, VoteItem r8, Boolean r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetVoteRes(Result r2, VoteItem r3, Boolean r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.info = r3;
        this.selected = r4;
        this.pick_list = Internal.immutableCopyOf("pick_list", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetVoteRes) == true) goto L8;
        return false;
    L8:
        GetVoteRes r6 = (GetVoteRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.info, r6.info) == false) goto L19;
        if (Internal.equals(this.selected, r6.selected) == false) goto L19;
        if (this.pick_list.equals(r6.pick_list) == false) goto L19;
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
        VoteItem r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.selected;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.pick_list.hashCode();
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
        r0.info = this.info;
        r0.selected = this.selected.booleanValue();
        r0.pick_list = Internal.copyOf(this.pick_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
