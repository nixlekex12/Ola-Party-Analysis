package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerGetAllGamesMultiLangsReq extends AndroidMessage<ServerGetAllGamesMultiLangsReq, Builder> {
    public static final ProtoAdapter<ServerGetAllGamesMultiLangsReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetAllGamesMultiLangsReq> CREATOR = null;
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> langs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String region;

    public static final class Builder extends Message.Builder<ServerGetAllGamesMultiLangsReq, Builder> {
        public String country_code;
        public List<String> langs;
        public String region;

        public Builder() {
            this.langs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetAllGamesMultiLangsReq build() {
            return new ServerGetAllGamesMultiLangsReq(this.langs, this.country_code, this.region, super.buildUnknownFields());
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder langs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.langs = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetAllGamesMultiLangsReq> r0 = ProtoAdapter.newMessageAdapter(ServerGetAllGamesMultiLangsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ServerGetAllGamesMultiLangsReq(List<String> r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ServerGetAllGamesMultiLangsReq(List<String> r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.langs = Internal.immutableCopyOf("langs", r2);
        this.country_code = r3;
        this.region = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetAllGamesMultiLangsReq) == true) goto L8;
        return false;
    L8:
        ServerGetAllGamesMultiLangsReq r6 = (ServerGetAllGamesMultiLangsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.langs.equals(r6.langs) == false) goto L17;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L17;
        if (Internal.equals(this.region, r6.region) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.langs.hashCode()) * 37;
        String r2 = this.country_code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.region;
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
        r0.langs = Internal.copyOf(this.langs);
        r0.country_code = this.country_code;
        r0.region = this.region;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
