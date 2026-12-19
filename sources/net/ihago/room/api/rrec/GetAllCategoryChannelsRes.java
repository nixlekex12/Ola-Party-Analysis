package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllCategoryChannelsRes extends AndroidMessage<GetAllCategoryChannelsRes, Builder> {
    public static final ProtoAdapter<GetAllCategoryChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAllCategoryChannelsRes> CREATOR = null;
    public static final Integer DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.CategoryChannel#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Map<Integer, CategoryChannel> category_channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer offset;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer total;

    public static final class Builder extends Message.Builder<GetAllCategoryChannelsRes, Builder> {
        public Map<Integer, CategoryChannel> category_channels;
        public int offset;
        public Result result;
        public int total;

        public Builder() {
            this.category_channels = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllCategoryChannelsRes build() {
            return new GetAllCategoryChannelsRes(this.result, this.category_channels, Integer.valueOf(this.offset), Integer.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder category_channels(Map<Integer, CategoryChannel> r1) {
            Internal.checkElementsNotNull(r1);
            this.category_channels = r1;
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllCategoryChannelsRes> r0 = ProtoAdapter.newMessageAdapter(GetAllCategoryChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0;
        DEFAULT_TOTAL = 0;
    }

    public GetAllCategoryChannelsRes(Result r7, Map<Integer, CategoryChannel> r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAllCategoryChannelsRes(Result r2, Map<Integer, CategoryChannel> r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.category_channels = Internal.immutableCopyOf("category_channels", r3);
        this.offset = r4;
        this.total = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllCategoryChannelsRes) == true) goto L8;
        return false;
    L8:
        GetAllCategoryChannelsRes r6 = (GetAllCategoryChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.category_channels.equals(r6.category_channels) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.total, r6.total) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.category_channels.hashCode()) * 37;
        Integer r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.total;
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
        r0.category_channels = Internal.copyOf(this.category_channels);
        r0.offset = this.offset.intValue();
        r0.total = this.total.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
