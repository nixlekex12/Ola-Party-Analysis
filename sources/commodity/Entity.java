package commodity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Entity extends AndroidMessage<Entity, Builder> {
    public static final ProtoAdapter<Entity> ADAPTER = null;
    public static final Parcelable.Creator<Entity> CREATOR = null;
    public static final EntityType DEFAULT_ENTITY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _entity_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String entity_id;

    @WireField(adapter = "commodity.EntityType#ADAPTER", tag = 1)
    public final EntityType entity_type;

    public static final class Builder extends Message.Builder<Entity, Builder> {
        private int _entity_type_value;
        public String entity_id;
        public EntityType entity_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._entity_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Entity build() {
            return new Entity(this.entity_type, this._entity_type_value, this.entity_id, super.buildUnknownFields());
        }

        public Builder entity_id(String r1) {
            this.entity_id = r1;
            return this;
        }

        public Builder entity_type(EntityType r2) {
            this.entity_type = r2;
            if (r2 == EntityType.UNRECOGNIZED) goto L5;
            this._entity_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Entity> r0 = ProtoAdapter.newMessageAdapter(Entity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTITY_TYPE = EntityType.EntityTypeNone;
    }

    public Entity(EntityType r2, int r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Entity(EntityType r2, int r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_ENTITY_TYPE.getValue();
        this.entity_type = r2;
        this._entity_type_value = r3;
        this.entity_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Entity) == true) goto L8;
        return false;
    L8:
        Entity r6 = (Entity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.entity_type, r6.entity_type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._entity_type_value), Integer.valueOf(r6._entity_type_value)) == false) goto L17;
        if (Internal.equals(this.entity_id, r6.entity_id) == false) goto L17;
        return true;
    }

    public final int getEntity_typeValue() {
        return this._entity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        EntityType r2 = this.entity_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._entity_type_value) * 37;
        String r6 = this.entity_id;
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
        r0.entity_type = this.entity_type;
        Builder.access$002(r0, this._entity_type_value);
        r0.entity_id = this.entity_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
