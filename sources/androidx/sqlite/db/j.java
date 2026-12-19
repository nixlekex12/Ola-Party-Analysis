package androidx.sqlite.db;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface j extends Closeable {
    String D();

    void E();

    List<Pair<String, String>> F();

    @RequiresApi
    Cursor G(m r1, CancellationSignal r2);

    void H();

    Cursor I(m r1);

    void J(String r1) throws SQLException;

    void L();

    void M(String r1, Object[] r2) throws SQLException;

    void N();

    n U(String r1);

    Cursor X(String r1);

    boolean Y();

    @RequiresApi
    boolean Z();

    boolean isOpen();
}
