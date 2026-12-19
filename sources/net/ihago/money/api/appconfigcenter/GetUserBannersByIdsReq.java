package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserBannersByIdsReq extends AndroidMessage<GetUserBannersByIdsReq, Builder> {
    public static final ProtoAdapter<GetUserBannersByIdsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserBannersByIdsReq> CREATOR = null;
    public static final String DEFAULT_LANG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> banner_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lang;

    public static final class Builder extends Message.Builder<GetUserBannersByIdsReq, Builder> {
        public List<Integer> banner_ids;
        public String lang;

        public Builder() {
            this.banner_ids = Internal.newMutableList();
        }

        public Builder banner_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.banner_ids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserBannersByIdsReq build() {
            return new GetUserBannersByIdsReq(this.banner_ids, this.lang, super.buildUnknownFields());
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserBannersByIdsReq> r0 = ProtoAdapter.newMessageAdapter(GetUserBannersByIdsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserBannersByIdsReq(List<Integer> r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetUserBannersByIdsReq(List<Integer> r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.banner_ids = Internal.immutableCopyOf("banner_ids", r2);
        this.lang = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserBannersByIdsReq) == true) goto L8;
        return false;
    L8:
        GetUserBannersByIdsReq r6 = (GetUserBannersByIdsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.banner_ids.equals(r6.banner_ids) == false) goto L15;
        if (Internal.equals(this.lang, r6.lang) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.banner_ids.hashCode()) * 37;
        String r2 = this.lang;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.banner_ids = Internal.copyOf(this.banner_ids);
        r0.lang = this.lang;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
