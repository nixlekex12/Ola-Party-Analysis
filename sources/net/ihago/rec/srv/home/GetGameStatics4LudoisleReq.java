package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameStatics4LudoisleReq extends AndroidMessage<GetGameStatics4LudoisleReq, Builder> {
    public static final ProtoAdapter<GetGameStatics4LudoisleReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameStatics4LudoisleReq> CREATOR = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final Long DEFAULT_GVER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, Long> GStaVers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long GVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String GameLang;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetGameStatics4LudoisleReq, Builder> {
        public Map<Long, Long> GStaVers;
        public long GVer;
        public String GameLang;

        public Builder() {
            this.GStaVers = Internal.newMutableMap();
        }

        public Builder GStaVers(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStaVers = r1;
            return this;
        }

        public Builder GVer(Long r3) {
            this.GVer = r3.longValue();
            return this;
        }

        public Builder GameLang(String r1) {
            this.GameLang = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameStatics4LudoisleReq build() {
            return new GetGameStatics4LudoisleReq(Long.valueOf(this.GVer), this.GStaVers, this.GameLang, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetGameStatics4LudoisleReq> r0 = ProtoAdapter.newMessageAdapter(GetGameStatics4LudoisleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GVER = 0L;
    }

    public GetGameStatics4LudoisleReq(Long r2, Map<Long, Long> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGameStatics4LudoisleReq(Long r2, Map<Long, Long> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.GVer = r2;
        this.GStaVers = Internal.immutableCopyOf("GStaVers", r3);
        this.GameLang = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameStatics4LudoisleReq) == true) goto L8;
        return false;
    L8:
        GetGameStatics4LudoisleReq r6 = (GetGameStatics4LudoisleReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.GVer, r6.GVer) == false) goto L17;
        if (this.GStaVers.equals(r6.GStaVers) == false) goto L17;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.GVer;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.GStaVers.hashCode()) * 37;
        String r6 = this.GameLang;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.GVer = this.GVer.longValue();
        r0.GStaVers = Internal.copyOf(this.GStaVers);
        r0.GameLang = this.GameLang;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
