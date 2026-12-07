package com.viitor.data.local;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViitorLocalDatabase.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/viitor/data/local/ViitorLocalDatabase;", "Landroidx/room/RoomDatabase;", "()V", "vocabularyDao", "Lcom/viitor/data/local/VocabularyDao;", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes12.dex */
public abstract class ViitorLocalDatabase extends RoomDatabase {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile ViitorLocalDatabase INSTANCE;

    public abstract VocabularyDao vocabularyDao();

    /* compiled from: ViitorLocalDatabase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/viitor/data/local/ViitorLocalDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/viitor/data/local/ViitorLocalDatabase;", "getDatabase", "context", "Landroid/content/Context;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViitorLocalDatabase getDatabase(Context context) {
            ViitorLocalDatabase instance;
            Intrinsics.checkNotNullParameter(context, "context");
            ViitorLocalDatabase viitorLocalDatabase = ViitorLocalDatabase.INSTANCE;
            if (viitorLocalDatabase != null) {
                return viitorLocalDatabase;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                instance = (ViitorLocalDatabase) Room.databaseBuilder(applicationContext, ViitorLocalDatabase.class, "viitor_internal_db").fallbackToDestructiveMigration().build();
                Companion companion = ViitorLocalDatabase.INSTANCE;
                ViitorLocalDatabase.INSTANCE = instance;
            }
            return instance;
        }
    }
}
