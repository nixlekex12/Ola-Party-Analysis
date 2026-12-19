package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.channel.srv.mgr.Background;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPartyInfosRes extends AndroidMessage<GetPartyInfosRes, Builder> {
    public static final ProtoAdapter<GetPartyInfosRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyInfosRes> CREATOR = null;
    public static final Boolean DEFAULT_PARTY_COUNT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.edge.PartyInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PartyInfo> infos;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.channel.srv.mgr.Background#ADAPTER", tag = 10)
    public final Background party_background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean party_count_limit;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPartyInfosRes, Builder> {
        public List<PartyInfo> infos;
        public Page page;
        public Background party_background;
        public boolean party_count_limit;
        public Result result;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyInfosRes build() {
            return new GetPartyInfosRes(this.result, this.page, this.party_background, this.infos, Boolean.valueOf(this.party_count_limit), super.buildUnknownFields());
        }

        public Builder infos(List<PartyInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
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
        ProtoAdapter<GetPartyInfosRes> r0 = ProtoAdapter.newMessageAdapter(GetPartyInfosRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PARTY_COUNT_LIMIT = Boolean.FALSE;
    }

    public GetPartyInfosRes(Result r8, Page r9, Background r10, List<PartyInfo> r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPartyInfosRes(Result r2, Page r3, Background r4, List<PartyInfo> r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.party_background = r4;
        this.infos = Internal.immutableCopyOf("infos", r5);
        this.party_count_limit = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyInfosRes) == true) goto L8;
        return false;
    L8:
        GetPartyInfosRes r6 = (GetPartyInfosRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.party_background, r6.party_background) == false) goto L21;
        if (this.infos.equals(r6.infos) == false) goto L21;
        if (Internal.equals(this.party_count_limit, r6.party_count_limit) == false) goto L21;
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
        int r8 = (r5 + r7) * 37;
        Background r9 = this.party_background;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.infos.hashCode()) * 37;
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
        r0.party_background = this.party_background;
        r0.infos = Internal.copyOf(this.infos);
        r0.party_count_limit = this.party_count_limit.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
