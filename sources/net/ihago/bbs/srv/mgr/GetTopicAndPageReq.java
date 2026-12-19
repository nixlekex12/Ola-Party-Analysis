package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTopicAndPageReq extends AndroidMessage<GetTopicAndPageReq, Builder> {
    public static final ProtoAdapter<GetTopicAndPageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTopicAndPageReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final Boolean DEFAULT_PRE_LOAD = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean pre_load;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> recentlyVisitedTopics;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 1)
    public final PostInfo selector;

    public static final class Builder extends Message.Builder<GetTopicAndPageReq, Builder> {
        public String city;
        public float lat;
        public float lng;
        public boolean pre_load;
        public List<String> recentlyVisitedTopics;
        public PostInfo selector;

        public Builder() {
            this.recentlyVisitedTopics = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopicAndPageReq build() {
            return new GetTopicAndPageReq(this.selector, Float.valueOf(this.lng), Float.valueOf(this.lat), this.recentlyVisitedTopics, this.city, Boolean.valueOf(this.pre_load), super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder pre_load(Boolean r1) {
            this.pre_load = r1.booleanValue();
            return this;
        }

        public Builder recentlyVisitedTopics(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.recentlyVisitedTopics = r1;
            return this;
        }

        public Builder selector(PostInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopicAndPageReq> r0 = ProtoAdapter.newMessageAdapter(GetTopicAndPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_PRE_LOAD = Boolean.FALSE;
    }

    public GetTopicAndPageReq(PostInfo r9, Float r10, Float r11, List<String> r12, String r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTopicAndPageReq(PostInfo r2, Float r3, Float r4, List<String> r5, String r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.selector = r2;
        this.lng = r3;
        this.lat = r4;
        this.recentlyVisitedTopics = Internal.immutableCopyOf("recentlyVisitedTopics", r5);
        this.city = r6;
        this.pre_load = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopicAndPageReq) == true) goto L8;
        return false;
    L8:
        GetTopicAndPageReq r6 = (GetTopicAndPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.selector, r6.selector) == false) goto L23;
        if (Internal.equals(this.lng, r6.lng) == false) goto L23;
        if (Internal.equals(this.lat, r6.lat) == false) goto L23;
        if (this.recentlyVisitedTopics.equals(r6.recentlyVisitedTopics) == false) goto L23;
        if (Internal.equals(this.city, r6.city) == false) goto L23;
        if (Internal.equals(this.pre_load, r6.pre_load) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        PostInfo r2 = this.selector;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.lng;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.lat;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.recentlyVisitedTopics.hashCode()) * 37;
        String r12 = this.city;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.pre_load;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.selector = this.selector;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.recentlyVisitedTopics = Internal.copyOf(this.recentlyVisitedTopics);
        r0.city = this.city;
        r0.pre_load = this.pre_load.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
