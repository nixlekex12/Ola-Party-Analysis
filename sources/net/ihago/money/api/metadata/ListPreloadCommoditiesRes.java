package net.ihago.money.api.metadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.money.api.globalmetadata.Commodity;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListPreloadCommoditiesRes extends AndroidMessage<ListPreloadCommoditiesRes, Builder> {
    public static final ProtoAdapter<ListPreloadCommoditiesRes> ADAPTER = null;
    public static final Parcelable.Creator<ListPreloadCommoditiesRes> CREATOR = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Commodity#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Commodity> commodities;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long version;

    public static final class Builder extends Message.Builder<ListPreloadCommoditiesRes, Builder> {
        public List<Commodity> commodities;
        public Page page;
        public Result result;
        public long version;

        public Builder() {
            this.commodities = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListPreloadCommoditiesRes build() {
            return new ListPreloadCommoditiesRes(this.result, this.page, this.commodities, Long.valueOf(this.version), super.buildUnknownFields());
        }

        public Builder commodities(List<Commodity> r1) {
            Internal.checkElementsNotNull(r1);
            this.commodities = r1;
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

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListPreloadCommoditiesRes> r0 = ProtoAdapter.newMessageAdapter(ListPreloadCommoditiesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0L;
    }

    public ListPreloadCommoditiesRes(Result r7, Page r8, List<Commodity> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ListPreloadCommoditiesRes(Result r2, Page r3, List<Commodity> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.commodities = Internal.immutableCopyOf("commodities", r4);
        this.version = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListPreloadCommoditiesRes) == true) goto L8;
        return false;
    L8:
        ListPreloadCommoditiesRes r6 = (ListPreloadCommoditiesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.commodities.equals(r6.commodities) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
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
        int r8 = (((r5 + r7) * 37) + this.commodities.hashCode()) * 37;
        Long r9 = this.version;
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
        r0.commodities = Internal.copyOf(this.commodities);
        r0.version = this.version.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
