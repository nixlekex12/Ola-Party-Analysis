package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StoryTabAggregateEntrance extends AndroidMessage<StoryTabAggregateEntrance, Builder> {
    public static final ProtoAdapter<StoryTabAggregateEntrance> ADAPTER = null;
    public static final Parcelable.Creator<StoryTabAggregateEntrance> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_ROOM_NUM = null;
    public static final String DEFAULT_SVGA = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long room_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, Integer> weights;

    public static final class Builder extends Message.Builder<StoryTabAggregateEntrance, Builder> {
        public String background_url;
        public List<String> cids;
        public String id;
        public String name;
        public long room_num;
        public String svga;
        public Map<String, Integer> weights;

        public Builder() {
            this.cids = Internal.newMutableList();
            this.weights = Internal.newMutableMap();
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StoryTabAggregateEntrance build() {
            return new StoryTabAggregateEntrance(this.id, this.name, this.cids, Long.valueOf(this.room_num), this.background_url, this.svga, this.weights, super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder room_num(Long r3) {
            this.room_num = r3.longValue();
            return this;
        }

        public Builder svga(String r1) {
            this.svga = r1;
            return this;
        }

        public Builder weights(Map<String, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.weights = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StoryTabAggregateEntrance> r0 = ProtoAdapter.newMessageAdapter(StoryTabAggregateEntrance.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOM_NUM = 0L;
    }

    public StoryTabAggregateEntrance(String r10, String r11, List<String> r12, Long r13, String r14, String r15, Map<String, Integer> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public StoryTabAggregateEntrance(String r2, String r3, List<String> r4, Long r5, String r6, String r7, Map<String, Integer> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.name = r3;
        this.cids = Internal.immutableCopyOf("cids", r4);
        this.room_num = r5;
        this.background_url = r6;
        this.svga = r7;
        this.weights = Internal.immutableCopyOf("weights", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StoryTabAggregateEntrance) == true) goto L8;
        return false;
    L8:
        StoryTabAggregateEntrance r6 = (StoryTabAggregateEntrance) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (this.cids.equals(r6.cids) == false) goto L25;
        if (Internal.equals(this.room_num, r6.room_num) == false) goto L25;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L25;
        if (Internal.equals(this.svga, r6.svga) == false) goto L25;
        if (this.weights.equals(r6.weights) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.cids.hashCode()) * 37;
        Long r9 = this.room_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.background_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.svga;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.weights.hashCode();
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
        r0.id = this.id;
        r0.name = this.name;
        r0.cids = Internal.copyOf(this.cids);
        r0.room_num = this.room_num.longValue();
        r0.background_url = this.background_url;
        r0.svga = this.svga;
        r0.weights = Internal.copyOf(this.weights);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
