package net.ihago.channel.srv.csearch;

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
public final class SearchChannelRes extends AndroidMessage<SearchChannelRes, Builder> {
    public static final ProtoAdapter<SearchChannelRes> ADAPTER = null;
    public static final Parcelable.Creator<SearchChannelRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.csearch.ChannelResult#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ChannelResult> channels;

    @WireField(adapter = "net.ihago.channel.srv.csearch.ExtInfo#ADAPTER", tag = 13)
    public final ExtInfo ext_info;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<SearchChannelRes, Builder> {
        public List<ChannelResult> channels;
        public ExtInfo ext_info;
        public Page page;
        public Result result;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchChannelRes build() {
            return new SearchChannelRes(this.result, this.page, this.channels, this.ext_info, super.buildUnknownFields());
        }

        public Builder channels(List<ChannelResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder ext_info(ExtInfo r1) {
            this.ext_info = r1;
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
        ProtoAdapter<SearchChannelRes> r0 = ProtoAdapter.newMessageAdapter(SearchChannelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SearchChannelRes(Result r7, Page r8, List<ChannelResult> r9, ExtInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SearchChannelRes(Result r2, Page r3, List<ChannelResult> r4, ExtInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.channels = Internal.immutableCopyOf("channels", r4);
        this.ext_info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchChannelRes) == true) goto L8;
        return false;
    L8:
        SearchChannelRes r6 = (SearchChannelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.channels.equals(r6.channels) == false) goto L19;
        if (Internal.equals(this.ext_info, r6.ext_info) == false) goto L19;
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
        int r8 = (((r5 + r7) * 37) + this.channels.hashCode()) * 37;
        ExtInfo r9 = this.ext_info;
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
        r0.channels = Internal.copyOf(this.channels);
        r0.ext_info = this.ext_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
