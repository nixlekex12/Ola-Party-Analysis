package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRecommendListRequest extends AndroidMessage<GetRecommendListRequest, Builder> {
    public static final ProtoAdapter<GetRecommendListRequest> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendListRequest> CREATOR = null;
    public static final Long DEFAULT_GENDER = null;
    public static final String DEFAULT_LOCATION_ID = "";
    public static final Integer DEFAULT_MAX_AGE = null;
    public static final Integer DEFAULT_MIN_AGE = null;
    public static final String DEFAULT_OPENID = "";
    public static final Boolean DEFAULT_REFRESH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String location_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer max_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer min_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String openid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean refresh;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 6)
    public final List<Integer> tags;

    public static final class Builder extends Message.Builder<GetRecommendListRequest, Builder> {
        public long gender;
        public String location_id;
        public int max_age;
        public int min_age;
        public String openid;
        public boolean refresh;
        public List<Integer> tags;

        public Builder() {
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendListRequest build() {
            return new GetRecommendListRequest(this.openid, Long.valueOf(this.gender), Integer.valueOf(this.min_age), Integer.valueOf(this.max_age), this.location_id, this.tags, Boolean.valueOf(this.refresh), super.buildUnknownFields());
        }

        public Builder gender(Long r3) {
            this.gender = r3.longValue();
            return this;
        }

        public Builder location_id(String r1) {
            this.location_id = r1;
            return this;
        }

        public Builder max_age(Integer r1) {
            this.max_age = r1.intValue();
            return this;
        }

        public Builder min_age(Integer r1) {
            this.min_age = r1.intValue();
            return this;
        }

        public Builder openid(String r1) {
            this.openid = r1;
            return this;
        }

        public Builder refresh(Boolean r1) {
            this.refresh = r1.booleanValue();
            return this;
        }

        public Builder tags(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendListRequest> r0 = ProtoAdapter.newMessageAdapter(GetRecommendListRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GENDER = 0L;
        DEFAULT_MIN_AGE = 0;
        DEFAULT_MAX_AGE = 0;
        DEFAULT_REFRESH = Boolean.FALSE;
    }

    public GetRecommendListRequest(String r10, Long r11, Integer r12, Integer r13, String r14, List<Integer> r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetRecommendListRequest(String r2, Long r3, Integer r4, Integer r5, String r6, List<Integer> r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.openid = r2;
        this.gender = r3;
        this.min_age = r4;
        this.max_age = r5;
        this.location_id = r6;
        this.tags = Internal.immutableCopyOf("tags", r7);
        this.refresh = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendListRequest) == true) goto L8;
        return false;
    L8:
        GetRecommendListRequest r6 = (GetRecommendListRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.openid, r6.openid) == false) goto L25;
        if (Internal.equals(this.gender, r6.gender) == false) goto L25;
        if (Internal.equals(this.min_age, r6.min_age) == false) goto L25;
        if (Internal.equals(this.max_age, r6.max_age) == false) goto L25;
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L25;
        if (this.tags.equals(r6.tags) == false) goto L25;
        if (Internal.equals(this.refresh, r6.refresh) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.openid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.gender;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.min_age;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.max_age;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.location_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.tags.hashCode()) * 37;
        Boolean r18 = this.refresh;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.openid = this.openid;
        r0.gender = this.gender.longValue();
        r0.min_age = this.min_age.intValue();
        r0.max_age = this.max_age.intValue();
        r0.location_id = this.location_id;
        r0.tags = Internal.copyOf(this.tags);
        r0.refresh = this.refresh.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
