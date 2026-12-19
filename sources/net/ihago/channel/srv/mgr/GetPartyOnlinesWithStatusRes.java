package net.ihago.channel.srv.mgr;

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
public final class GetPartyOnlinesWithStatusRes extends AndroidMessage<GetPartyOnlinesWithStatusRes, Builder> {
    public static final ProtoAdapter<GetPartyOnlinesWithStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyOnlinesWithStatusRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MemberWithStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MemberWithStatus> in_group;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MemberWithStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<MemberWithStatus> in_hago;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MemberWithStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<MemberWithStatus> members;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPartyOnlinesWithStatusRes, Builder> {
        public List<MemberWithStatus> in_group;
        public List<MemberWithStatus> in_hago;
        public List<MemberWithStatus> members;
        public Page page;
        public Result result;

        public Builder() {
            this.in_group = Internal.newMutableList();
            this.in_hago = Internal.newMutableList();
            this.members = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyOnlinesWithStatusRes build() {
            return new GetPartyOnlinesWithStatusRes(this.result, this.page, this.in_group, this.in_hago, this.members, super.buildUnknownFields());
        }

        public Builder in_group(List<MemberWithStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.in_group = r1;
            return this;
        }

        public Builder in_hago(List<MemberWithStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.in_hago = r1;
            return this;
        }

        public Builder members(List<MemberWithStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyOnlinesWithStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetPartyOnlinesWithStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPartyOnlinesWithStatusRes(Result r8, Page r9, List<MemberWithStatus> r10, List<MemberWithStatus> r11, List<MemberWithStatus> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPartyOnlinesWithStatusRes(Result r2, Page r3, List<MemberWithStatus> r4, List<MemberWithStatus> r5, List<MemberWithStatus> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.in_group = Internal.immutableCopyOf("in_group", r4);
        this.in_hago = Internal.immutableCopyOf("in_hago", r5);
        this.members = Internal.immutableCopyOf("members", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyOnlinesWithStatusRes) == true) goto L8;
        return false;
    L8:
        GetPartyOnlinesWithStatusRes r6 = (GetPartyOnlinesWithStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.in_group.equals(r6.in_group) == false) goto L21;
        if (this.in_hago.equals(r6.in_hago) == false) goto L21;
        if (this.members.equals(r6.members) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((r5 + r3) * 37) + this.in_group.hashCode()) * 37) + this.in_hago.hashCode()) * 37) + this.members.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.in_group = Internal.copyOf(this.in_group);
        r0.in_hago = Internal.copyOf(this.in_hago);
        r0.members = Internal.copyOf(this.members);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
