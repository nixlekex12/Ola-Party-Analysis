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
public final class V5GangUpParam extends AndroidMessage<V5GangUpParam, Builder> {
    public static final ProtoAdapter<V5GangUpParam> ADAPTER = null;
    public static final Parcelable.Creator<V5GangUpParam> CREATOR = null;
    public static final String DEFAULT_SEX = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> convene_filters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sex;

    public static final class Builder extends Message.Builder<V5GangUpParam, Builder> {
        public Map<String, String> convene_filters;
        public List<String> gids;
        public String sex;

        public Builder() {
            this.gids = Internal.newMutableList();
            this.convene_filters = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public V5GangUpParam build() {
            return new V5GangUpParam(this.gids, this.sex, this.convene_filters, super.buildUnknownFields());
        }

        public Builder convene_filters(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.convene_filters = r1;
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder sex(String r1) {
            this.sex = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<V5GangUpParam> r0 = ProtoAdapter.newMessageAdapter(V5GangUpParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public V5GangUpParam(List<String> r2, String r3, Map<String, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public V5GangUpParam(List<String> r2, String r3, Map<String, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gids = Internal.immutableCopyOf("gids", r2);
        this.sex = r3;
        this.convene_filters = Internal.immutableCopyOf("convene_filters", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof V5GangUpParam) == true) goto L8;
        return false;
    L8:
        V5GangUpParam r6 = (V5GangUpParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.gids.equals(r6.gids) == false) goto L17;
        if (Internal.equals(this.sex, r6.sex) == false) goto L17;
        if (this.convene_filters.equals(r6.convene_filters) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.gids.hashCode()) * 37;
        String r2 = this.sex;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.convene_filters.hashCode();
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
        r0.gids = Internal.copyOf(this.gids);
        r0.sex = this.sex;
        r0.convene_filters = Internal.copyOf(this.convene_filters);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
