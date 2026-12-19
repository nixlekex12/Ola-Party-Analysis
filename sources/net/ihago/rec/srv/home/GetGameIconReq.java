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
public final class GetGameIconReq extends AndroidMessage<GetGameIconReq, Builder> {
    public static final ProtoAdapter<GetGameIconReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameIconReq> CREATOR = null;
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_OS = "";
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String os;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String region;

    public static final class Builder extends Message.Builder<GetGameIconReq, Builder> {
        public List<String> gids;
        public String lang;
        public String os;
        public String region;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameIconReq build() {
            return new GetGameIconReq(this.gids, this.region, this.os, this.lang, super.buildUnknownFields());
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameIconReq> r0 = ProtoAdapter.newMessageAdapter(GetGameIconReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameIconReq(List<String> r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGameIconReq(List<String> r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gids = Internal.immutableCopyOf("gids", r2);
        this.region = r3;
        this.os = r4;
        this.lang = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameIconReq) == true) goto L8;
        return false;
    L8:
        GetGameIconReq r6 = (GetGameIconReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.gids.equals(r6.gids) == false) goto L19;
        if (Internal.equals(this.region, r6.region) == false) goto L19;
        if (Internal.equals(this.os, r6.os) == false) goto L19;
        if (Internal.equals(this.lang, r6.lang) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.gids.hashCode()) * 37;
        String r2 = this.region;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.os;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.lang;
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
        r0.gids = Internal.copyOf(this.gids);
        r0.region = this.region;
        r0.os = this.os;
        r0.lang = this.lang;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
