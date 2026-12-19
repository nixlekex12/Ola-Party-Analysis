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
public final class GetPartyInfoRes extends AndroidMessage<GetPartyInfoRes, Builder> {
    public static final ProtoAdapter<GetPartyInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_PARTY_COUNT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.PartyInfoChannel#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<PartyInfoChannel> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 14)
    public final List<Long> family_show_uids;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.channel.srv.mgr.Background#ADAPTER", tag = 13)
    public final Background party_background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean party_count_limit;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPartyInfoRes, Builder> {
        public List<PartyInfoChannel> channels;
        public List<Long> family_show_uids;
        public Page page;
        public Background party_background;
        public boolean party_count_limit;
        public Result result;

        public Builder() {
            this.channels = Internal.newMutableList();
            this.family_show_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyInfoRes build() {
            return new GetPartyInfoRes(this.result, this.page, this.channels, this.party_background, this.family_show_uids, Boolean.valueOf(this.party_count_limit), super.buildUnknownFields());
        }

        public Builder channels(List<PartyInfoChannel> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder family_show_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_show_uids = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder party_background(Background r1) {
            this.party_background = r1;
            return this;
        }

        public Builder party_count_limit(Boolean r1) {
            this.party_count_limit = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPartyInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PARTY_COUNT_LIMIT = Boolean.FALSE;
    }

    public GetPartyInfoRes(Result r9, Page r10, List<PartyInfoChannel> r11, Background r12, List<Long> r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetPartyInfoRes(Result r2, Page r3, List<PartyInfoChannel> r4, Background r5, List<Long> r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.page = r3;
        this.channels = Internal.immutableCopyOf("channels", r4);
        this.party_background = r5;
        this.family_show_uids = Internal.immutableCopyOf("family_show_uids", r6);
        this.party_count_limit = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyInfoRes) == true) goto L8;
        return false;
    L8:
        GetPartyInfoRes r6 = (GetPartyInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (this.channels.equals(r6.channels) == false) goto L23;
        if (Internal.equals(this.party_background, r6.party_background) == false) goto L23;
        if (this.family_show_uids.equals(r6.family_show_uids) == false) goto L23;
        if (Internal.equals(this.party_count_limit, r6.party_count_limit) == false) goto L23;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.channels.hashCode()) * 37;
        Background r9 = this.party_background;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.family_show_uids.hashCode()) * 37;
        Boolean r12 = this.party_count_limit;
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
        r0.page = this.page;
        r0.channels = Internal.copyOf(this.channels);
        r0.party_background = this.party_background;
        r0.family_show_uids = Internal.copyOf(this.family_show_uids);
        r0.party_count_limit = this.party_count_limit.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
