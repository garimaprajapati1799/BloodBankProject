package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pojo.Donordetails;
import com.pojo.Loginpojo;
import com.pojo.Raiserequestpojo;

public class BloodDonorRegisterationDao {
	public static Connection myConnection() {
		Connection cn=null;
		try {
	
			Class.forName("com.mysql.jdbc.Driver");
			try {
				cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "Anshuv@0711");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (ClassNotFoundException e) {
			System.err.println("Connection not created");
			e.printStackTrace();
		}
		return cn;
	}
public static boolean saveDonorsDetails(Donordetails d) {
	
	Connection cn = myConnection();
	String insert = "insert into donor_details(dId,donor_name,donor_mob,age,d_mail,date_of_registeration,blood_group,Pswrd,role) values(?,?,?,?,?,?,?,?,?)";
	try {
		PreparedStatement ps = cn.prepareStatement(insert);
		ps.setInt(1,d.getdId());
		ps.setString(2, d.getDonorName());
		ps.setString(3, d.getDonorMob());
		ps.setInt(4, d.getAge());
		ps.setString(5, d.getdMail());
		ps.setString(6, d.getDateOfRegiteration());
		ps.setString(7, d.getDonorBloodGroup());
		ps.setString(8, d.getPassword());
		ps.setString(9, d.getRole());
		int a= ps.executeUpdate();
		if(a>0) {
			System.out.println("Data inserted");
		return true;
		}
	} catch (SQLException e) {
		System.err.println("Data not inserted");
		e.printStackTrace();
	}
	return false;
}
public static List<Donordetails> allData(){
	Connection cn = myConnection();
	List<Donordetails> li = new ArrayList<>();
	String fetch="select * from Donor_details";
	try {
		PreparedStatement ps = cn.prepareStatement(fetch);
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			Donordetails d = new Donordetails();
			d.setdId(rs.getInt(1));
			d.setDonorName(rs.getString(2));
			d.setDonorMob(rs.getString(3));
			d.setAge(rs.getInt(4));
			d.setdMail(rs.getString(5));
			d.setDateOfRegiteration(rs.getString(6));
			d.setDonorBloodGroup(rs.getString(7));
			d.setRole(rs.getString(9));
            li.add(d);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return li;
}
public static int deleteData(int id) {
	Connection cn = myConnection();
	String delete = "delete from donor_details where did=?";
	try {
		PreparedStatement ps = cn.prepareStatement(delete);
		ps.setInt(1,id);
		int i = ps.executeUpdate();
		if(i>0)
		{
			System.out.println("Data deleted");
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	return 0;
}
public static Donordetails fetchById(int id) {
	Connection cn = myConnection();
	Donordetails d = new Donordetails();
	String fetch = "select *from donor_details where dId = ?";
	try {
		PreparedStatement ps = cn.prepareStatement(fetch);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			d.setdId(rs.getInt(1));
			d.setDonorName(rs.getString(2));
			d.setDonorMob(rs.getString(3));
			d.setAge(rs.getInt(4));
			d.setdMail(rs.getString(5));
			d.setDonorBloodGroup(rs.getString(7));
			d.setDateOfRegiteration(rs.getString(6));	
			d.setRole(rs.getString(9));
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return d;
}
public static int updateData(Donordetails d) {
	Connection cn = myConnection();
	String update = "update donor_details set donor_name = ?,donor_mob = ?,age = ?,d_mail=?,date_of_registeration=?,blood_group=? where dId = ?";
	try {
		PreparedStatement ps = cn.prepareStatement(update);
		ps.setString(1, d.getDonorName());
		ps.setString(2, d.getDonorMob());
		ps.setInt(3, d.getAge());
		ps.setString(4, d.getdMail());
		ps.setString(5, d.getDateOfRegiteration());
		ps.setString(6, d.getDonorBloodGroup());
		ps.setInt(7, d.getdId());
		ps.executeUpdate();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return 0;
}
public static Donordetails LoginData(Loginpojo lp) {
	Connection cn = myConnection();
    Donordetails d = new Donordetails();
	int count = 0;
	String login = "select * from donor_details where d_mail=? AND Pswrd = ?";
	try {
		PreparedStatement ps = cn.prepareStatement(login);
		ps.setString(1, lp.getD_mail());
		ps.setString(2, lp.getPswrd());
		ResultSet rs  = ps.executeQuery();
	    while(rs.next())
	    {
	    	d.setdId(rs.getInt("dId"));
	    	d.setDonorName(rs.getString("donor_name"));
	    	d.setDonorMob(rs.getString("donor_mob"));
	    	d.setAge(rs.getInt("age"));
	    	d.setdMail(rs.getString("d_mail"));
	    	d.setDateOfRegiteration(rs.getString("date_of_registeration"));
	    	d.setDonorBloodGroup(rs.getString("blood_group"));
	    	d.setRole(rs.getString("role"));
	    }
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return d ;
}
public static int saveRaiseData(Raiserequestpojo r) {
	Connection cn = myConnection();
	String insertRaise = "insert into raise_request (pname,mob_num,bgroup,p_age,user_id) values(?,?,?,?,?)";
	int i = 0;
	try {
		PreparedStatement ps = cn.prepareStatement(insertRaise);
		ps.setString(1, r.getPname());
		ps.setString(2, r.getPmob());
		ps.setString(3, r.getBgroup());	
		ps.setInt(4, r.getpAge());
		ps.setInt(5, r.getUid());
		 i =ps.executeUpdate();
	} 
	catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return i;
}
public static List<Raiserequestpojo> raiseRequestByID(int id){
	Connection cn = myConnection();
	List<Raiserequestpojo> list1 = new ArrayList<Raiserequestpojo>();
	String requestFetchById = "select * from raise_request where user_id = ?";
	try {
		PreparedStatement ps = cn.prepareStatement(requestFetchById);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			Raiserequestpojo r = new Raiserequestpojo();
			r.setUid(rs.getInt("user_id"));
			r.setId(rs.getInt("id"));
			r.setPname(rs.getString("pname"));
			r.setPmob(rs.getString("mob_num"));
			r.setBgroup(rs.getString("bgroup"));
			r.setpAge(rs.getInt("p_age"));
			list1.add(r);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return list1;
}
public static List<Raiserequestpojo> viewAllRaiseRequest(int id){
	Connection cn = myConnection();
    List<Raiserequestpojo> list = new ArrayList<Raiserequestpojo>();
    String viewAll="select * from raise_request where user_id <> ?";
    try {
		PreparedStatement ps = cn.prepareStatement(viewAll);
		ps.setInt(1,id);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			Raiserequestpojo r = new Raiserequestpojo();
			r.setId(rs.getInt("id"));
			r.setPname(rs.getString("pname"));
			r.setpAge(rs.getInt("p_age"));
			r.setBgroup(rs.getString("bgroup"));
			r.setPmob(rs.getString("mob_num"));
			list.add(r);
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return list;
}
public static int deleteRequestData(int id) {
	Connection cn = myConnection();
	String delete = "delete from raise_request where id=?";
	try {
		PreparedStatement ps = cn.prepareStatement(delete);
		ps.setInt(1,id);
		int i = ps.executeUpdate();
		if(i>0)
		{
			System.out.println("Request deleted");
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	return 0;
}
}
