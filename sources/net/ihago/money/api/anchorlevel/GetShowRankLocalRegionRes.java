package net.ihago.money.api.anchorlevel;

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
public final class GetShowRankLocalRegionRes extends AndroidMessage<GetShowRankLocalRegionRes, Builder> {
    public static final ProtoAdapter<GetShowRankLocalRegionRes> ADAPTER = null;
    public static final Parcelable.Creator<GetShowRankLocalRegionRes> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final Boolean DEFAULT_HAS_MORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean has_more;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.RankMember#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RankMember> members;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.RankMember#ADAPTER", tag = 13)
    public final RankMember mine;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetShowRankLocalRegionRes, Builder> {
        public String cursor;
        public boolean has_more;
        public List<RankMember> members;
        public RankMember mine;
        public Result result;

        public Builder() {
            this.members = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetShowRankLocalRegionRes build() {
            return new GetShowRankLocalRegionRes(this.result, this.members, this.cursor, Boolean.valueOf(this.has_more), this.mine, super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder members(List<RankMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder mine(RankMember r1) {
            this.mine = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetShowRankLocalRegionRes> r0 = ProtoAdapter.newMessageAdapter(GetShowRankLocalRegionRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_MORE = Boolean.FALSE;
    }

    public GetShowRankLocalRegionRes(Result r8, List<RankMember> r9, String r10, Boolean r11, RankMember r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetShowRankLocalRegionRes(Result r2, List<RankMember> r3, String r4, Boolean r5, RankMember r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.members = Internal.immutableCopyOf("members", r3);
        this.cursor = r4;
        this.has_more = r5;
        this.mine = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetShowRankLocalRegionRes) == true) goto L8;
        return false;
    L8:
        GetShowRankLocalRegionRes r6 = (GetShowRankLocalRegionRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.members.equals(r6.members) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L21;
        if (Internal.equals(this.mine, r6.mine) == false) goto L21;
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
        int r5 = (((r1 + r4) * 37) + this.members.hashCode()) * 37;
        String r6 = this.cursor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.has_more;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RankMember r12 = this.mine;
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
        r0.members = Internal.copyOf(this.members);
        r0.cursor = this.cursor;
        r0.has_more = this.has_more.booleanValue();
        r0.mine = this.mine;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
