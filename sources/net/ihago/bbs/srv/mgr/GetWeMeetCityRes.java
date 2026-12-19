package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetWeMeetCityRes extends AndroidMessage<GetWeMeetCityRes, Builder> {
    public static final ProtoAdapter<GetWeMeetCityRes> ADAPTER = null;
    public static final Parcelable.Creator<GetWeMeetCityRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CityTab#ADAPTER", tag = 11)
    public final CityTab city_tab;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.WemeetTab#ADAPTER", tag = 14)
    public final WemeetTab wemeet_tab;

    public static final class Builder extends Message.Builder<GetWeMeetCityRes, Builder> {
        public CityTab city_tab;
        public Result result;
        public WemeetTab wemeet_tab;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWeMeetCityRes build() {
            return new GetWeMeetCityRes(this.result, this.city_tab, this.wemeet_tab, super.buildUnknownFields());
        }

        public Builder city_tab(CityTab r1) {
            this.city_tab = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder wemeet_tab(WemeetTab r1) {
            this.wemeet_tab = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetWeMeetCityRes> r0 = ProtoAdapter.newMessageAdapter(GetWeMeetCityRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetWeMeetCityRes(Result r2, CityTab r3, WemeetTab r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetWeMeetCityRes(Result r2, CityTab r3, WemeetTab r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.city_tab = r3;
        this.wemeet_tab = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWeMeetCityRes) == true) goto L8;
        return false;
    L8:
        GetWeMeetCityRes r6 = (GetWeMeetCityRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.city_tab, r6.city_tab) == false) goto L17;
        if (Internal.equals(this.wemeet_tab, r6.wemeet_tab) == false) goto L17;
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
        CityTab r6 = this.city_tab;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        WemeetTab r9 = this.wemeet_tab;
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
        r0.city_tab = this.city_tab;
        r0.wemeet_tab = this.wemeet_tab;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
