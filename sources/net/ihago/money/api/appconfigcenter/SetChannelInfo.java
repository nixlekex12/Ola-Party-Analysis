package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetChannelInfo extends AndroidMessage<SetChannelInfo, Builder> {
    public static final ProtoAdapter<SetChannelInfo> ADAPTER = null;
    public static final Parcelable.Creator<SetChannelInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_REGION = null;
    public static final Integer DEFAULT_LOCATION = null;
    public static final Long DEFAULT_TTL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String cid;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.ActivityBannerInfo#ADAPTER", tag = 11)
    public final ActivityBannerInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final Map<String, String> link_url_params;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long ttl;

    public static final class Builder extends Message.Builder<SetChannelInfo, Builder> {
        public String cid;
        public ActivityBannerInfo info;
        public boolean is_region;
        public Map<String, String> link_url_params;
        public int location;
        public long ttl;

        public Builder() {
            this.link_url_params = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetChannelInfo build() {
            return new SetChannelInfo(Boolean.valueOf(this.is_region), this.cid, this.info, Long.valueOf(this.ttl), Integer.valueOf(this.location), this.link_url_params, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder info(ActivityBannerInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder is_region(Boolean r1) {
            this.is_region = r1.booleanValue();
            return this;
        }

        public Builder link_url_params(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.link_url_params = r1;
            return this;
        }

        public Builder location(Integer r1) {
            this.location = r1.intValue();
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetChannelInfo> r0 = ProtoAdapter.newMessageAdapter(SetChannelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_REGION = Boolean.FALSE;
        DEFAULT_TTL = 0L;
        DEFAULT_LOCATION = 0;
    }

    public SetChannelInfo(Boolean r9, String r10, ActivityBannerInfo r11, Long r12, Integer r13, Map<String, String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public SetChannelInfo(Boolean r2, String r3, ActivityBannerInfo r4, Long r5, Integer r6, Map<String, String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.is_region = r2;
        this.cid = r3;
        this.info = r4;
        this.ttl = r5;
        this.location = r6;
        this.link_url_params = Internal.immutableCopyOf("link_url_params", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetChannelInfo) == true) goto L8;
        return false;
    L8:
        SetChannelInfo r6 = (SetChannelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.is_region, r6.is_region) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.info, r6.info) == false) goto L23;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L23;
        if (Internal.equals(this.location, r6.location) == false) goto L23;
        if (this.link_url_params.equals(r6.link_url_params) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_region;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ActivityBannerInfo r9 = this.info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ttl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.location;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.link_url_params.hashCode();
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_region = this.is_region.booleanValue();
        r0.cid = this.cid;
        r0.info = this.info;
        r0.ttl = this.ttl.longValue();
        r0.location = this.location.intValue();
        r0.link_url_params = Internal.copyOf(this.link_url_params);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
