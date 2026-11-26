package course.examples.datamanagement.fileexternal;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

public class ExternalFileWriteReadActivity extends Activity {
	private final String TAG = "ExtFileWriteRead";

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);

		// Android 15+ draws apps edge to edge: keep the content clear of the system bars
		View root = findViewById(R.id.linearLayout);
		int pl = root.getPaddingLeft(), pt = root.getPaddingTop(), pr = root.getPaddingRight(), pb = root.getPaddingBottom();
		root.setOnApplyWindowInsetsListener((v, insets) -> {
			v.setPadding(pl + insets.getSystemWindowInsetLeft(), pt + insets.getSystemWindowInsetTop(),
					pr + insets.getSystemWindowInsetRight(), pb + insets.getSystemWindowInsetBottom());
			return insets;
		});

		if (Environment.MEDIA_MOUNTED.equals(Environment
				.getExternalStorageState())) {

			String fileName = "painter.png";
			File outFile = new File(
					getExternalFilesDir(Environment.DIRECTORY_PICTURES),
					fileName);
			
			if (!outFile.exists())
				copyImageToMemory(outFile);
			
			ImageView imageview = findViewById(R.id.image);
			imageview.setImageURI(Uri.parse("file://" + outFile.getAbsolutePath()));
		
		}
	}

	private void copyImageToMemory(File outFile) {
		try {

			BufferedOutputStream os = new BufferedOutputStream(
					new FileOutputStream(outFile));

			BufferedInputStream is = new BufferedInputStream(getResources()
					.openRawResource(R.raw.painter));

			copy(is, os);

		} catch (FileNotFoundException e) {
			Log.e(TAG, "FileNotFoundException");
		}
	}

	private void copy(InputStream is, OutputStream os) {
		final byte[] buf = new byte[1024];
		int numBytes;
		try {
			while (-1 != (numBytes = is.read(buf))) {
				os.write(buf, 0, numBytes);
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				is.close();
				os.close();
			} catch (IOException e) {
				Log.e(TAG, "IOException");

			}
		}
	}
}