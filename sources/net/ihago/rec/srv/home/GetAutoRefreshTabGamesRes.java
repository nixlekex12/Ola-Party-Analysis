package net.ihago.rec.srv.home;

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
public final class GetAutoRefreshTabGamesRes extends AndroidMessage<GetAutoRefreshTabGamesRes, Builder> {
    public static final ProtoAdapter<GetAutoRefreshTabGamesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAutoRefreshTabGamesRes> CREATOR = null;
    public static final Long DEFAULT_TID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.Item#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Item> Items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long TID;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetAutoRefreshTabGamesRes, Builder> {
        public List<Item> Items;
        public long TID;
        public Result result;

        public Builder() {
            this.Items = Internal.newMutableList();
        }

        public Builder Items(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.Items = r1;
            return this;
        }

        public Builder TID(Long r3) {
            this.TID = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAutoRefreshTabGamesRes build() {
            return new GetAutoRefreshTabGamesRes(this.result, Long.valueOf(this.TID), this.Items, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAutoRefreshTabGamesRes> r0 = ProtoAdapter.newMessageAdapter(GetAutoRefreshTabGamesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0L;
    }

    public GetAutoRefreshTabGamesRes(Result r2, Long r3, List<Item> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetAutoRefreshTabGamesRes(Result r2, Long r3, List<Item> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.TID = r3;
        this.Items = Internal.immutableCopyOf("Items", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAutoRefreshTabGamesRes) == true) goto L8;
        return false;
    L8:
        GetAutoRefreshTabGamesRes r6 = (GetAutoRefreshTabGamesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.TID, r6.TID) == false) goto L17;
        if (this.Items.equals(r6.Items) == false) goto L17;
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
        Long r6 = this.TID;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.Items.hashCode();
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
        r0.TID = this.TID.longValue();
        r0.Items = Internal.copyOf(this.Items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
