package com.jvcare.util;

public class PaginationUtil {
    
    private int currentPage;
    private int pageSize;
    private int totalItems;
    private int totalPages;
    
    public PaginationUtil(int currentPage, int pageSize, int totalItems) {
        this.currentPage = currentPage > 0 ? currentPage : 1;
        this.pageSize = pageSize > 0 ? pageSize : 10;
        this.totalItems = totalItems;
        this.totalPages = (int) Math.ceil((double) totalItems / this.pageSize);
    }
    
    public int getOffset() {
        return (currentPage - 1) * pageSize;
    }
    
    public int getLimit() {
        return pageSize;
    }
    
    public boolean hasPrevious() {
        return currentPage > 1;
    }
    
    public boolean hasNext() {
        return currentPage < totalPages;
    }
    
    public int getPreviousPage() {
        return hasPrevious() ? currentPage - 1 : 1;
    }
    
    public int getNextPage() {
        return hasNext() ? currentPage + 1 : totalPages;
    }
    
    public int getCurrentPage() { return currentPage; }
    public int getPageSize() { return pageSize; }
    public int getTotalItems() { return totalItems; }
    public int getTotalPages() { return totalPages; }
}